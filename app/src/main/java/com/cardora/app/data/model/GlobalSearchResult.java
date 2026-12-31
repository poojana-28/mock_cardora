package com.cardora.app.data.model;

import androidx.annotation.NonNull;

import java.util.Objects;

/**
 * Unified result item returned by Cardora's Global Search across flashcards,
 * categories, cultural facts, and learning materials.
 */
public class GlobalSearchResult {

    public enum Type {
        FLASHCARD("Flashcard"),
        CATEGORY("Category"),
        CULTURAL_FACT("Cultural Fact"),
        ARTICLE("Article");

        private final String label;

        Type(@NonNull String label) {
            this.label = label;
        }

        @NonNull
        public String getLabel() {
            return label;
        }
    }

    private final Type type;
    private final String id;
    private final String title;
    private final String subtitle;
    private final String category;

    public GlobalSearchResult(
            @NonNull Type type,
            @NonNull String id,
            @NonNull String title,
            @NonNull String subtitle,
            @NonNull String category
    ) {
        this.type = Objects.requireNonNull(type, "type must not be null");
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.title = Objects.requireNonNull(title, "title must not be null");
        this.subtitle = Objects.requireNonNull(subtitle, "subtitle must not be null");
        this.category = Objects.requireNonNull(category, "category must not be null");
    }

    @NonNull public Type getType() { return type; }
    @NonNull public String getId() { return id; }
    @NonNull public String getTitle() { return title; }
    @NonNull public String getSubtitle() { return subtitle; }
    @NonNull public String getCategory() { return category; }
}
