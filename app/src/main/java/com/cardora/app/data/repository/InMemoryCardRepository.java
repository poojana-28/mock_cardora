package com.cardora.app.data.repository;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.cardora.app.core.constants.AppConstants;
import com.cardora.app.data.local.CulturalSeedData;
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
        cards.addAll(CulturalSeedData.getFlashcards());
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

    @NonNull
    @Override
    public List<CardItem> searchCards(@NonNull String query, @NonNull String category) {
        String normalized = query.trim().toLowerCase();
        List<CardItem> base = getCardsByCategory(category);
        if (normalized.isEmpty()) {
            return base;
        }
        List<CardItem> matches = new ArrayList<>();
        for (CardItem item : base) {
            if (item.getTitle().toLowerCase().contains(normalized)
                    || item.getSubtitle().toLowerCase().contains(normalized)
                    || item.getCategory().toLowerCase().contains(normalized)
                    || item.getExplanation().toLowerCase().contains(normalized)) {
                matches.add(item);
            }
        }
        return Collections.unmodifiableList(matches);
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
