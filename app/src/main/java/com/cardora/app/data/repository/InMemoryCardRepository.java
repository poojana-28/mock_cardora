package com.cardora.app.data.repository;

import androidx.annotation.NonNull;

import com.cardora.app.data.model.CardItem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Initial in-memory implementation of {@link CardRepository}.
 * Seeded with starter flashcards across categories so all tabs are immediately populated.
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

    @Override
    public void addCard(@NonNull CardItem card) {
        cards.add(0, Objects.requireNonNull(card, "card must not be null"));
    }

    @Override
    public int getCardCount() {
        return cards.size();
    }
}
