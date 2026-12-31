package com.cardora.app.data.model;

import androidx.annotation.NonNull;

import java.util.Objects;

/**
 * Domain model representing a bookmarked flashcard reference.
 */
public class Bookmark {

    private final long id;
    private final String cardId;
    private final long createdAt;

    public Bookmark(long id, @NonNull String cardId, long createdAt) {
        this.id = id;
        this.cardId = Objects.requireNonNull(cardId, "cardId must not be null");
        this.createdAt = createdAt;
    }

    public long getId() {
        return id;
    }

    @NonNull
    public String getCardId() {
        return cardId;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Bookmark other)) return false;
        return id == other.id && createdAt == other.createdAt && cardId.equals(other.cardId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, cardId, createdAt);
    }
}
