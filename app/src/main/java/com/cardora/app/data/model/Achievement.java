package com.cardora.app.data.model;

import androidx.annotation.NonNull;

import java.util.Objects;

/**
 * Domain model representing a learner milestone achievement.
 */
public class Achievement {

    private final String id;
    private final String title;
    private final String description;
    private final int targetCount;
    private final boolean unlocked;
    private final long unlockedAt;

    public Achievement(
            @NonNull String id,
            @NonNull String title,
            @NonNull String description,
            int targetCount,
            boolean unlocked,
            long unlockedAt
    ) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.title = Objects.requireNonNull(title, "title must not be null");
        this.description = Objects.requireNonNull(description, "description must not be null");
        this.targetCount = Math.max(1, targetCount);
        this.unlocked = unlocked;
        this.unlockedAt = unlockedAt;
    }

    @NonNull
    public String getId() {
        return id;
    }

    @NonNull
    public String getTitle() {
        return title;
    }

    @NonNull
    public String getDescription() {
        return description;
    }

    public int getTargetCount() {
        return targetCount;
    }

    public boolean isUnlocked() {
        return unlocked;
    }

    public long getUnlockedAt() {
        return unlockedAt;
    }
}
