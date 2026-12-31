package com.cardora.app;

import android.app.Application;

import com.cardora.app.data.repository.CardRepository;
import com.cardora.app.data.repository.InMemoryCardRepository;

/**
 * Custom Application entry point for Cardora.
 * Holds app-wide dependencies and provides a clean seam for future DI frameworks.
 */
public class CardoraApp extends Application {

    private CardRepository cardRepository;

    @Override
    public void onCreate() {
        super.onCreate();
        cardRepository = new InMemoryCardRepository();
    }

    public CardRepository getCardRepository() {
        return cardRepository;
    }
}
