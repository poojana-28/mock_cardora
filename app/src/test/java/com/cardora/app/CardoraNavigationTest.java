package com.cardora.app;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import com.cardora.app.core.constants.AppConstants;
import com.cardora.app.core.navigation.AppTab;
import com.cardora.app.data.model.CardItem;
import com.cardora.app.data.repository.InMemoryCardRepository;

import org.junit.Test;

import java.util.List;

/**
 * Local unit tests verifying Cardora's 5-tab navigation mapping and deck filtering.
 */
public class CardoraNavigationTest {

    @Test
    public void appTabs_containAllFiveDestinations() {
        assertEquals(5, AppTab.values().length);
        assertEquals(AppTab.HOME, AppTab.fromMenuItemId(R.id.nav_home));
        assertEquals(AppTab.FLASHCARDS, AppTab.fromMenuItemId(R.id.nav_flashcards));
        assertEquals(AppTab.QUICK, AppTab.fromMenuItemId(R.id.nav_quick));
        assertEquals(AppTab.LEARN, AppTab.fromMenuItemId(R.id.nav_learn));
        assertEquals(AppTab.PROFILE, AppTab.fromMenuItemId(R.id.nav_profile));
        // Unknown id safely falls back to Home
        assertEquals(AppTab.HOME, AppTab.fromMenuItemId(-1));
    }

    @Test
    public void repository_supportsCategoryFilteringAndAllCategory() {
        InMemoryCardRepository repository = new InMemoryCardRepository();
        List<CardItem> all = repository.getAllCards();
        assertEquals(4, all.size());
        assertEquals("All", AppConstants.CATEGORY_ALL);

        long androidCount = all.stream()
                .filter(card -> "Android".equalsIgnoreCase(card.getCategory()))
                .count();
        assertTrue(androidCount >= 2);
    }
}
