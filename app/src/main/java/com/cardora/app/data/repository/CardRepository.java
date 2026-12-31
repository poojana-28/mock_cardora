package com.cardora.app.data.repository;

import androidx.annotation.NonNull;

import com.cardora.app.data.model.CardItem;

import java.util.List;

/**
 * Repository contract abstracting card data sources (local DB, preferences, or remote API).
 */
public interface CardRepository {

    @NonNull
    List<CardItem> getAllCards();

    void addCard(@NonNull CardItem card);

    int getCardCount();
}
