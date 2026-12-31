package com.cardora.app;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import com.cardora.app.data.local.CulturalSeedData;
import com.cardora.app.data.model.CardItem;
import com.cardora.app.data.model.Category;

import org.junit.Test;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Unit tests validating Cardora's 42 detailed cultural flashcards dataset.
 */
public class CulturalSeedDataTest {

    @Test
    public void culturalSeed_containsAtLeastFortyUniqueDetailedCards() {
        List<CardItem> cards = CulturalSeedData.getFlashcards();
        assertTrue("Expected at least 40 cultural flashcards", cards.size() >= 40);
        assertEquals(42, cards.size());

        Set<String> ids = new HashSet<>();
        for (CardItem card : cards) {
            assertTrue("Duplicate card id: " + card.getId(), ids.add(card.getId()));
            assertFalse("Question missing for " + card.getId(), card.getTitle().trim().isEmpty());
            assertFalse("Answer missing for " + card.getId(), card.getSubtitle().trim().isEmpty());
            assertFalse("Explanation missing for " + card.getId(), card.getExplanation().trim().isEmpty());
            assertFalse("Category missing for " + card.getId(), card.getCategory().trim().isEmpty());
            assertFalse("Image key missing for " + card.getId(), card.getImageResName().trim().isEmpty());
        }
    }

    @Test
    public void culturalSeed_coversAllSixRegions() {
        List<String> expectedRegions = Arrays.asList(
                "Indian", "Japanese", "Chinese", "African", "European", "American"
        );
        List<Category> categories = CulturalSeedData.getCategories();
        assertEquals(6, categories.size());

        List<CardItem> cards = CulturalSeedData.getFlashcards();
        for (String region : expectedRegions) {
            long count = cards.stream().filter(c -> region.equals(c.getCategory())).count();
            assertTrue("Region " + region + " should have multiple cards", count >= 6);
        }
    }
}
