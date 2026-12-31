package com.cardora.app.data.local;

import android.content.Context;
import android.content.SharedPreferences;

import androidx.annotation.NonNull;

import com.cardora.app.data.model.DailyChallengeRules;
import com.cardora.app.data.model.QuizQuestion;
import com.cardora.app.data.repository.QuizRepository;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Random;

/**
 * Manages daily cultural challenges, random seeded question selection,
 * reward points, and strict single-completion persistence via SharedPreferences.
 */
public class DailyChallengeManager {

    private static final String PREFS_NAME = "cardora_daily_challenges";
    private static final String KEY_TOTAL_POINTS = "total_points";
    private static final String KEY_COMPLETED_PREFIX = "completed_";

    private final SharedPreferences prefs;

    public DailyChallengeManager(@NonNull Context context) {
        this.prefs = context.getApplicationContext().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    @NonNull
    public String getTodayKey() {
        return new SimpleDateFormat("yyyyMMdd", Locale.US).format(new Date());
    }

    @NonNull
    private String completedKey(@NonNull String dateKey, @NonNull String difficulty) {
        return KEY_COMPLETED_PREFIX + dateKey + "_" + difficulty.toLowerCase(Locale.US);
    }

    public boolean isCompletedToday(@NonNull String difficulty) {
        return prefs.getBoolean(completedKey(getTodayKey(), difficulty), false);
    }

    public int getTotalPoints() {
        return prefs.getInt(KEY_TOTAL_POINTS, 0);
    }

    public int getCompletedTodayCount() {
        int count = 0;
        if (isCompletedToday(QuizQuestion.DIFFICULTY_EASY)) count++;
        if (isCompletedToday(QuizQuestion.DIFFICULTY_MEDIUM)) count++;
        if (isCompletedToday(QuizQuestion.DIFFICULTY_HARD)) count++;
        return count;
    }

    /**
     * Deterministically shuffles the day's questions for the given difficulty so
     * every day produces a fresh random selection that stays consistent all day.
     */
    @NonNull
    public List<QuizQuestion> getTodayQuestions(
            @NonNull QuizRepository quizRepository,
            @NonNull String difficulty
    ) {
        List<QuizQuestion> pool = new ArrayList<>(quizRepository.getQuestionsByDifficulty(difficulty));
        long seed = (getTodayKey() + "_" + difficulty.toLowerCase(Locale.US)).hashCode();
        Collections.shuffle(pool, new Random(seed));
        int limit = Math.min(DailyChallengeRules.QUESTIONS_PER_CHALLENGE, pool.size());
        return new ArrayList<>(pool.subList(0, limit));
    }

    /**
     * Attempts to complete today's challenge and award reward points exactly once.
     *
     * @return points awarded, or 0 if incomplete or already completed today.
     */
    public int completeChallengeIfEligible(
            @NonNull String difficulty,
            int correctCount,
            int answeredCount,
            int totalQuestions
    ) {
        String key = completedKey(getTodayKey(), difficulty);
        boolean alreadyCompleted = prefs.getBoolean(key, false);
        if (!DailyChallengeRules.canComplete(answeredCount, totalQuestions, alreadyCompleted)) {
            return 0;
        }
        int earned = DailyChallengeRules.calculateReward(difficulty, correctCount, totalQuestions);
        int updatedTotal = getTotalPoints() + earned;
        prefs.edit()
                .putBoolean(key, true)
                .putInt(KEY_TOTAL_POINTS, updatedTotal)
                .apply();
        return earned;
    }
}
