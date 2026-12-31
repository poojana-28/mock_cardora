package com.cardora.app.data.model;

import androidx.annotation.NonNull;

import java.util.Objects;

/**
 * Domain model tracking offline study progress per category.
 */
public class StudyProgress {

    private final String category;
    private final int reviewedCount;
    private final int masteredCount;
    private final long lastStudiedAt;

    public StudyProgress(
            @NonNull String category,
            int reviewedCount,
            int masteredCount,
            long lastStudiedAt
    ) {
        this.category = Objects.requireNonNull(category, "category must not be null");
        this.reviewedCount = Math.max(0, reviewedCount);
        this.masteredCount = Math.max(0, masteredCount);
        this.lastStudiedAt = lastStudiedAt;
    }

    @NonNull
    public String getCategory() {
        return category;
    }

    public int getReviewedCount() {
        return reviewedCount;
    }

    public int getMasteredCount() {
        return masteredCount;
    }

    public long getLastStudiedAt() {
        return lastStudiedAt;
    }
}
