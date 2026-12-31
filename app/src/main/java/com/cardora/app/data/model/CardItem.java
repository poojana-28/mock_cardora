package com.cardora.app.data.model;

import androidx.annotation.NonNull;

import java.util.Objects;

/**
 * Core domain model representing a card entry in Cardora.
 */
public class CardItem {

    private final String id;
    private final String title;
    private final String subtitle;
    private final String category;

    public CardItem(
            @NonNull String id,
            @NonNull String title,
            @NonNull String subtitle,
            @NonNull String category
    ) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.title = Objects.requireNonNull(title, "title must not be null");
        this.subtitle = Objects.requireNonNull(subtitle, "subtitle must not be null");
        this.category = Objects.requireNonNull(category, "category must not be null");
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
    public String getSubtitle() {
        return subtitle;
    }

    @NonNull
    public String getCategory() {
        return category;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CardItem other)) return false;
        return id.equals(other.id)
                && title.equals(other.title)
                && subtitle.equals(other.subtitle)
                && category.equals(other.category);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, subtitle, category);
    }
}
