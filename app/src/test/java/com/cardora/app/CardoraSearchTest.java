package com.cardora.app;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import com.cardora.app.core.constants.AppConstants;
import com.cardora.app.data.model.CardItem;
import com.cardora.app.data.repository.InMemoryCardRepository;

import org.junit.Test;

import java.util.List;

/**
 * Unit tests verifying flashcard search accuracy across questions, answers,
 * categories, combined filters, empty queries, and non-matching queries.
 */
public class CardoraSearchTest {

    @Test
    public void searchByQuestion_matchesDiwaliCard() {
        InMemoryCardRepository repo = new InMemoryCardRepository();
        List<CardItem> results = repo.searchCards("Festival of Lights", AppConstants.CATEGORY_ALL);
        assertEquals(1, results.size());
        assertEquals("Diwali (Deepavali)", results.get(0).getSubtitle());
    }

    @Test
    public void searchByAnswer_isCaseInsensitive() {
        InMemoryCardRepository repo = new InMemoryCardRepository();
        List<CardItem> results = repo.searchCards("kintsugi", AppConstants.CATEGORY_ALL);
        assertEquals(1, results.size());
        assertEquals("Japanese", results.get(0).getCategory());
    }

    @Test
    public void searchByCategory_returnsAllMatchingRegionCards() {
        InMemoryCardRepository repo = new InMemoryCardRepository();
        // 7 cards in the African category itself
        assertEquals(7, repo.searchCards("african", "African").size());
        // Across All, also matches American Jazz card referencing African American traditions
        assertEquals(8, repo.searchCards("african", AppConstants.CATEGORY_ALL).size());
    }

    @Test
    public void searchCombinedWithCategoryFilter_narrowsAccurately() {
        InMemoryCardRepository repo = new InMemoryCardRepository();
        List<CardItem> jpTea = repo.searchCards("matcha", "Japanese");
        assertEquals(1, jpTea.size());

        List<CardItem> afTea = repo.searchCards("matcha", "African");
        assertTrue(afTea.isEmpty());
    }

    @Test
    public void blankQueryReturnsCategoryList_andUnknownQueryReturnsEmpty() {
        InMemoryCardRepository repo = new InMemoryCardRepository();
        assertEquals(42, repo.searchCards("   ", AppConstants.CATEGORY_ALL).size());
        assertEquals(8, repo.searchCards("", "Indian").size());
        assertTrue(repo.searchCards("xyznonexistenttoken", AppConstants.CATEGORY_ALL).isEmpty());
    }
}
