package com.cardora.app;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

import com.cardora.app.core.constants.AppConstants;
import com.cardora.app.data.model.CardItem;
import com.cardora.app.data.repository.InMemoryCardRepository;

import org.junit.Test;

/**
 * Local unit tests validating Cardora identity constants and repository contracts.
 */
public class CardoraThemeResourcesTest {

    @Test
    public void appConstants_matchCardoraIdentity() {
        assertEquals("Cardora", AppConstants.APP_NAME);
        assertEquals("cardora_prefs", AppConstants.PREFS_NAME);
    }

    @Test
    public void cardItems_supportEqualityAndDistinctIds() {
        CardItem indigo = new CardItem("c-1", "Indigo", "Primary token", "Palette");
        CardItem indigoCopy = new CardItem("c-1", "Indigo", "Primary token", "Palette");
        CardItem lavender = new CardItem("c-2", "Lavender", "Accent token", "Palette");

        assertEquals(indigo, indigoCopy);
        assertNotEquals(indigo, lavender);

        InMemoryCardRepository repo = new InMemoryCardRepository();
        repo.addCard(indigo);
        repo.addCard(lavender);
        assertTrue(repo.getCardCount() >= 3);
    }
}
