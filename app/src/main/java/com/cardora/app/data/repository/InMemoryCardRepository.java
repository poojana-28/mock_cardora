package com.cardora.app.data.repository;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.cardora.app.core.constants.AppConstants;
import com.cardora.app.data.model.CardItem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * In-memory implementation of {@link CardRepository} used for fast local JVM unit tests.
 */
public class InMemoryCardRepository implements CardRepository {

    private final List<CardItem> cards = new ArrayList<>();

    public InMemoryCardRepository() {
        cards.add(new CardItem(
                "welcome-1",
                "Welcome to Cardora",
                "Your clean native Android foundation with Material 3 is ready.",
                "Getting Started"
        ));
        cards.add(new CardItem(
                "card-2",
                "What is Material 3?",
                "Google's adaptable design system built on color tokens, typography, and shapes.",
                "Design"
        ));
        cards.add(new CardItem(
                "card-3",
                "Why use ViewModel?",
                "Holds UI state across configuration changes like screen rotation.",
                "Android"
        ));
        cards.add(new CardItem(
                "card-4",
                "What does Repository do?",
                "Abstracts data sources so UI code stays decoupled from storage details.",
                "Android"
        ));
    }

    @NonNull
    @Override
    public List<CardItem> getAllCards() {
        return Collections.unmodifiableList(new ArrayList<>(cards));
    }

    @NonNull
    @Override
    public List<CardItem> getCardsByCategory(@NonNull String category) {
        if (AppConstants.CATEGORY_ALL.equalsIgnoreCase(category)) {
            return getAllCards();
        }
        List<CardItem> filtered = new ArrayList<>();
        for (CardItem item : cards) {
            if (category.equalsIgnoreCase(item.getCategory())) {
                filtered.add(item);
            }
        }
        return Collections.unmodifiableList(filtered);
    }

    @Nullable
    @Override
    public CardItem getCardById(@NonNull String id) {
        for (CardItem item : cards) {
            if (item.getId().equals(id)) {
                return item;
            }
        }
        return null;
    }

    @Override
    public void addCard(@NonNull CardItem card) {
        cards.add(0, Objects.requireNonNull(card, "card must not be null"));
    }

    @Override
    public boolean updateCard(@NonNull CardItem card) {
        for (int i = 0; i < cards.size(); i++) {
            if (cards.get(i).getId().equals(card.getId())) {
                cards.set(i, card);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean deleteCard(@NonNull String id) {
        return cards.removeIf(item -> item.getId().equals(id));
    }

    @Override
    public int getCardCount() {
        return cards.size();
    }
}
