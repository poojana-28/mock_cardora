package com.cardora.app;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import com.cardora.app.data.model.CardItem;
import com.cardora.app.data.repository.CardRepository;
import com.cardora.app.data.repository.InMemoryCardRepository;

import org.junit.Test;

/**
 * Local unit tests verifying core Cardora repository and model behavior.
 */
public class CardRepositoryTest {

    @Test
    public void initialRepository_containsSeededCulturalCards() {
        CardRepository repository = new InMemoryCardRepository();
        assertFalse(repository.getAllCards().isEmpty());
        assertEquals(42, repository.getCardCount());
        assertEquals("Indian", repository.getAllCards().get(0).getCategory());
    }

    @Test
    public void addCard_incrementsCountAndPrependsItem() {
        CardRepository repository = new InMemoryCardRepository();
        CardItem newCard = new CardItem("card-new", "What is Chai?", "Spiced Indian tea", "Indian",
                "Masala chai combines black tea with ginger, cardamom, and milk.", "ic_culture_food");

        repository.addCard(newCard);

        assertEquals(43, repository.getCardCount());
        assertEquals(newCard, repository.getAllCards().get(0));
    }
}
