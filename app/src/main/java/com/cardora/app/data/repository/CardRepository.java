package com.cardora.app.data.repository;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.cardora.app.data.model.CardItem;

import java.util.List;

/**
 * Repository contract abstracting flashcard CRUD operations.
 */
public interface CardRepository {

    @NonNull
    List<CardItem> getAllCards();

    @NonNull
    List<CardItem> getCardsByCategory(@NonNull String category);

    @NonNull
    List<CardItem> searchCards(@NonNull String query, @NonNull String category);

    @Nullable
    CardItem getCardById(@NonNull String id);

    void addCard(@NonNull CardItem card);

    boolean updateCard(@NonNull CardItem card);

    boolean deleteCard(@NonNull String id);

    int getCardCount();
}
