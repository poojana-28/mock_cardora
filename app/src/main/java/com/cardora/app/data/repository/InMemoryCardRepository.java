package com.cardora.app.data.repository;

import androidx.annotation.NonNull;

import com.cardora.app.data.model.CardItem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Initial in-memory implementation of {@link CardRepository}.
 * Can be swapped for Room or SharedPreferences persistence without modifying UI code.
 */
public class InMemoryCardRepository implements CardRepository {

    private final List<CardItem> cards = new ArrayList<>();

    public InMemoryCardRepository() {
        cards.add(new CardItem(
                "welcome-1",
                "Welcome to Cardora",
                "Your clean native Android foundation is ready.",
                "Getting Started"
        ));
    }

    @NonNull
    @Override
    public List<CardItem> getAllCards() {
        return Collections.unmodifiableList(new ArrayList<>(cards));
    }

    @Override
    public void addCard(@NonNull CardItem card) {
        cards.add(Objects.requireNonNull(card, "card must not be null"));
    }

    @Override
    public int getCardCount() {
        return cards.size();
    }
}
