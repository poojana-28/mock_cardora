package com.cardora.app.data.model;

import androidx.annotation.NonNull;

import java.util.Objects;

/**
 * Domain model representing a flashcard/quiz category.
 */
public class Category {

    private final String id;
    private final String name;
    private final String description;
    private final String colorHex;

    public Category(
            @NonNull String id,
            @NonNull String name,
            @NonNull String description,
            @NonNull String colorHex
    ) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.name = Objects.requireNonNull(name, "name must not be null");
        this.description = Objects.requireNonNull(description, "description must not be null");
        this.colorHex = Objects.requireNonNull(colorHex, "colorHex must not be null");
    }

    @NonNull
    public String getId() {
        return id;
    }

    @NonNull
    public String getName() {
        return name;
    }

    @NonNull
    public String getDescription() {
        return description;
    }

    @NonNull
    public String getColorHex() {
        return colorHex;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Category other)) return false;
        return id.equals(other.id)
                && name.equals(other.name)
                && description.equals(other.description)
                && colorHex.equals(other.colorHex);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, description, colorHex);
    }
}
