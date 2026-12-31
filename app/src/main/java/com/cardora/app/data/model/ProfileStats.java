package com.cardora.app.data.model;

/**
 * Pure Java calculator deriving Profile statistics and overall learning progress
 * from saved SQLite record counts.
 */
public final class ProfileStats {

    private final int studiedCards;
    private final int totalCards;
    private final int completedQuizzes;
    private final int correctAnswers;
    private final int totalQuestionsAnswered;
    private final int savedBookmarks;

    public ProfileStats(
            int studiedCards,
            int totalCards,
            int completedQuizzes,
            int correctAnswers,
            int totalQuestionsAnswered,
            int savedBookmarks
    ) {
        this.studiedCards = Math.max(0, studiedCards);
        this.totalCards = Math.max(0, totalCards);
        this.completedQuizzes = Math.max(0, completedQuizzes);
        this.correctAnswers = Math.max(0, correctAnswers);
        this.totalQuestionsAnswered = Math.max(0, totalQuestionsAnswered);
        this.savedBookmarks = Math.max(0, savedBookmarks);
    }

    public int getStudiedCards() {
        return studiedCards;
    }

    public int getTotalCards() {
        return totalCards;
    }

    public int getCompletedQuizzes() {
        return completedQuizzes;
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public int getIncorrectAnswers() {
        return Math.max(0, totalQuestionsAnswered - correctAnswers);
    }

    public int getAccuracyPercentage() {
        if (totalQuestionsAnswered <= 0) return 0;
        return Math.round((correctAnswers * 100f) / totalQuestionsAnswered);
    }

    public int getOverallProgressPercentage() {
        if (totalCards <= 0) return 0;
        int pct = Math.round((studiedCards * 100f) / totalCards);
        return Math.min(100, Math.max(0, pct));
    }

    public int getSavedBookmarks() {
        return savedBookmarks;
    }
}
