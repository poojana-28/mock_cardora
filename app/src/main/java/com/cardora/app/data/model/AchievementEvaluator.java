package com.cardora.app.data.model;

import androidx.annotation.NonNull;

import java.util.ArrayList;
import java.util.List;

/**
 * Pure Java evaluator determining which Cardora achievement badges qualify
 * for automatic unlocking based on actual user progress.
 */
public final class AchievementEvaluator {

    public static final String ACH_FIRST_REVIEW = "ach-first-review";
    public static final String ACH_TEN_REVIEWS = "ach-ten-reviews";
    public static final String ACH_TWENTY_FIVE_REVIEWS = "ach-twenty-five-reviews";
    public static final String ACH_DECK_BUILDER = "ach-five-cards";
    public static final String ACH_BOOKMARKER = "ach-bookmarker";
    public static final String ACH_MASTER_COLLECTOR = "ach-five-bookmarks";
    public static final String ACH_QUIZ_STARTER = "ach-quiz-master";
    public static final String ACH_DAILY_CHAMPION = "ach-daily-challenge";

    private AchievementEvaluator() {
        // Prevent instantiation
    }

    @NonNull
    public static List<String> getQualifiedAchievementIds(
            int reviewedCards,
            int totalCards,
            int bookmarkCount,
            int completedQuizzes,
            int completedChallenges
    ) {
        List<String> qualified = new ArrayList<>();
        if (reviewedCards >= 1) qualified.add(ACH_FIRST_REVIEW);
        if (reviewedCards >= 10) qualified.add(ACH_TEN_REVIEWS);
        if (reviewedCards >= 25) qualified.add(ACH_TWENTY_FIVE_REVIEWS);
        if (totalCards >= 43) qualified.add(ACH_DECK_BUILDER);
        if (bookmarkCount >= 2) qualified.add(ACH_BOOKMARKER);
        if (bookmarkCount >= 5) qualified.add(ACH_MASTER_COLLECTOR);
        if (completedQuizzes >= 1) qualified.add(ACH_QUIZ_STARTER);
        if (completedChallenges >= 1) qualified.add(ACH_DAILY_CHAMPION);
        return qualified;
    }
}
