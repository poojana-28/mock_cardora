package com.cardora.app.data.model;

import androidx.annotation.NonNull;

import java.util.Objects;

/**
 * Domain model representing a completed quiz score entry.
 */
public class QuizScore {

    private final long id;
    private final String category;
    private final int correctCount;
    private final int totalQuestions;
    private final long takenAt;

    public QuizScore(long id, @NonNull String category, int correctCount, int totalQuestions, long takenAt) {
        this.id = id;
        this.category = Objects.requireNonNull(category, "category must not be null");
        this.correctCount = Math.max(0, correctCount);
        this.totalQuestions = Math.max(0, totalQuestions);
        this.takenAt = takenAt;
    }

    public long getId() {
        return id;
    }

    @NonNull
    public String getCategory() {
        return category;
    }

    public int getCorrectCount() {
        return correctCount;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public long getTakenAt() {
        return takenAt;
    }

    public int getPercentage() {
        if (totalQuestions == 0) return 0;
        return Math.round((correctCount * 100f) / totalQuestions);
    }
}
