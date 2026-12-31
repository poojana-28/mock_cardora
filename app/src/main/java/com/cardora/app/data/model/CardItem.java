package com.cardora.app.data.model;

import androidx.annotation.NonNull;

import java.util.Objects;

/**
 * Core domain model representing a cultural flashcard in Cardora.
 * Holds question (title), answer (subtitle), detailed explanation, category,
 * and local drawable image key.
 */
public class CardItem {

    public static final String DEFAULT_IMAGE_RES = "ic_culture_heritage";

    private final String id;
    private final String title;
    private final String subtitle;
    private final String category;
    private final String explanation;
    private final String imageResName;

    public CardItem(
            @NonNull String id,
            @NonNull String title,
            @NonNull String subtitle,
            @NonNull String category
    ) {
        this(id, title, subtitle, category, "", DEFAULT_IMAGE_RES);
    }

    public CardItem(
            @NonNull String id,
            @NonNull String title,
            @NonNull String subtitle,
            @NonNull String category,
            @NonNull String explanation,
            @NonNull String imageResName
    ) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.title = Objects.requireNonNull(title, "title must not be null");
        this.subtitle = Objects.requireNonNull(subtitle, "subtitle must not be null");
        this.category = Objects.requireNonNull(category, "category must not be null");
        this.explanation = Objects.requireNonNull(explanation, "explanation must not be null");
        this.imageResName = Objects.requireNonNull(imageResName, "imageResName must not be null");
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

    @NonNull
    public String getExplanation() {
        return explanation;
    }

    @NonNull
    public String getImageResName() {
        return imageResName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CardItem other)) return false;
        return id.equals(other.id)
                && title.equals(other.title)
                && subtitle.equals(other.subtitle)
                && category.equals(other.category)
                && explanation.equals(other.explanation)
                && imageResName.equals(other.imageResName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, subtitle, category, explanation, imageResName);
    }
}
