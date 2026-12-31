package com.cardora.app;

import android.app.Application;
import android.database.sqlite.SQLiteException;
import android.util.Log;

import androidx.annotation.NonNull;

import com.cardora.app.data.local.CardoraDbHelper;
import com.cardora.app.data.local.DailyChallengeManager;
import com.cardora.app.data.model.Achievement;
import com.cardora.app.data.repository.AchievementRepository;
import com.cardora.app.data.repository.BookmarkRepository;
import com.cardora.app.data.repository.CardRepository;
import com.cardora.app.data.repository.CategoryRepository;
import com.cardora.app.data.repository.ProgressRepository;
import com.cardora.app.data.repository.QuizRepository;
import com.cardora.app.data.repository.SqliteCardRepository;

import java.util.List;

/**
 * Custom Application entry point initializing Cardora's offline SQLite database
 * and exposing all repository instances.
 */
public class CardoraApp extends Application {

    private CardoraDbHelper dbHelper;
    private CardRepository cardRepository;
    private CategoryRepository categoryRepository;
    private BookmarkRepository bookmarkRepository;
    private QuizRepository quizRepository;
    private ProgressRepository progressRepository;
    private AchievementRepository achievementRepository;
    private DailyChallengeManager dailyChallengeManager;

    @Override
    public void onCreate() {
        super.onCreate();
        dbHelper = new CardoraDbHelper(this);
        // Eagerly trigger schema creation & idempotent seeding on first launch safely
        try {
            dbHelper.getWritableDatabase();
        } catch (SQLiteException e) {
            Log.e("CardoraApp", "Failed to initialize SQLite database on startup", e);
        }

        cardRepository = new SqliteCardRepository(dbHelper);
        categoryRepository = new CategoryRepository(dbHelper);
        bookmarkRepository = new BookmarkRepository(dbHelper);
        quizRepository = new QuizRepository(dbHelper);
        progressRepository = new ProgressRepository(dbHelper);
        achievementRepository = new AchievementRepository(dbHelper);
        dailyChallengeManager = new DailyChallengeManager(this);
    }

    @NonNull
    public CardoraDbHelper getDbHelper() {
        return dbHelper;
    }

    @NonNull
    public CardRepository getCardRepository() {
        return cardRepository;
    }

    @NonNull
    public CategoryRepository getCategoryRepository() {
        return categoryRepository;
    }

    @NonNull
    public BookmarkRepository getBookmarkRepository() {
        return bookmarkRepository;
    }

    @NonNull
    public QuizRepository getQuizRepository() {
        return quizRepository;
    }

    @NonNull
    public ProgressRepository getProgressRepository() {
        return progressRepository;
    }

    @NonNull
    public AchievementRepository getAchievementRepository() {
        return achievementRepository;
    }

    @NonNull
    public DailyChallengeManager getDailyChallengeManager() {
        return dailyChallengeManager;
    }

    /**
     * Evaluates all achievement rules against actual saved progress and unlocks
     * any newly earned badges. Returns the newly unlocked badges.
     */
    @NonNull
    public List<Achievement> syncAchievementsWithProgress() {
        return achievementRepository.evaluateAndUnlockAll(
                progressRepository.getTotalReviewedCount(),
                cardRepository.getCardCount(),
                bookmarkRepository.getBookmarkCount(),
                quizRepository.getScoreCount(),
                dailyChallengeManager.getCompletedTodayCount()
        );
    }
}
