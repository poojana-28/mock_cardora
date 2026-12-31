package com.cardora.app.data.model;

import androidx.annotation.NonNull;

/**
 * Pure Java rules engine for Daily Cultural Challenge points and completion guards.
 * Prevents completing unfinished challenges and prevents double-awarding rewards.
 */
public final class DailyChallengeRules {

    public static final int QUESTIONS_PER_CHALLENGE = 3;

    private DailyChallengeRules() {
        // Prevent instantiation
    }

    public static int pointsPerCorrect(@NonNull String difficulty) {
        if (QuizQuestion.DIFFICULTY_HARD.equalsIgnoreCase(difficulty)) {
            return 35;
        } else if (QuizQuestion.DIFFICULTY_MEDIUM.equalsIgnoreCase(difficulty)) {
            return 20;
        }
        return 10;
    }

    public static int completionBonus(@NonNull String difficulty) {
        if (QuizQuestion.DIFFICULTY_HARD.equalsIgnoreCase(difficulty)) {
            return 70;
        } else if (QuizQuestion.DIFFICULTY_MEDIUM.equalsIgnoreCase(difficulty)) {
            return 40;
        }
        return 20;
    }

    public static int maxPointsForChallenge(@NonNull String difficulty, int questionCount) {
        return (pointsPerCorrect(difficulty) * Math.max(0, questionCount)) + completionBonus(difficulty);
    }

    public static boolean canComplete(int answeredCount, int totalQuestions, boolean alreadyCompleted) {
        return !alreadyCompleted && totalQuestions > 0 && answeredCount >= totalQuestions;
    }

    public static int calculateReward(@NonNull String difficulty, int correctCount, int totalQuestions) {
        if (totalQuestions <= 0) return 0;
        int clampedCorrect = Math.max(0, Math.min(correctCount, totalQuestions));
        return (clampedCorrect * pointsPerCorrect(difficulty)) + completionBonus(difficulty);
    }
}
