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
    public void initialRepository_containsSeededCards() {
        CardRepository repository = new InMemoryCardRepository();
        assertFalse(repository.getAllCards().isEmpty());
        assertEquals(4, repository.getCardCount());
        assertEquals("Welcome to Cardora", repository.getAllCards().get(0).getTitle());
    }

    @Test
    public void addCard_incrementsCountAndPrependsItem() {
        CardRepository repository = new InMemoryCardRepository();
        CardItem newCard = new CardItem("card-new", "Project Notes", "Draft architecture ideas", "Android");

        repository.addCard(newCard);

        assertEquals(5, repository.getCardCount());
        assertEquals(newCard, repository.getAllCards().get(0));
    }
}
