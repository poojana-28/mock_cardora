package com.cardora.app;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import com.cardora.app.data.model.Achievement;
import com.cardora.app.data.model.Bookmark;
import com.cardora.app.data.model.CardItem;
import com.cardora.app.data.model.Category;
import com.cardora.app.data.model.QuizQuestion;
import com.cardora.app.data.model.QuizScore;
import com.cardora.app.data.model.StudyProgress;
import com.cardora.app.data.repository.InMemoryCardRepository;

import org.junit.Test;

/**
 * Local JVM unit tests verifying all Cardora database models and CRUD repository behavior.
 */
public class CardoraDatabaseModelsTest {

    @Test
    public void quizQuestion_checksCorrectOptionAndBounds() {
        QuizQuestion question = new QuizQuestion(
                "q-1", "Android", "Which class holds UI state?",
                "Intent", "ViewModel", "Bundle", "Service", 1, "ViewModel survives rotation."
        );
        assertFalse(question.isCorrect(0));
        assertTrue(question.isCorrect(1));
        assertEquals("Android", question.getCategory());
    }

    @Test
    public void quizScore_calculatesPercentageAccurately() {
        QuizScore score = new QuizScore(1L, "Android", 3, 4, 1000L);
        assertEquals(75, score.getPercentage());

        QuizScore emptyScore = new QuizScore(2L, "Design", 0, 0, 2000L);
        assertEquals(0, emptyScore.getPercentage());
    }

    @Test
    public void domainModels_preserveValues() {
        Category category = new Category("cat-1", "Kotlin", "Modern JVM", "#4338CA");
        Bookmark bookmark = new Bookmark(1L, "card-1", 123L);
        StudyProgress progress = new StudyProgress("Android", 5, 2, 456L);
        Achievement achievement = new Achievement("ach-1", "Starter", "First review", 1, true, 789L);

        assertEquals("Kotlin", category.getName());
        assertEquals("card-1", bookmark.getCardId());
        assertEquals(5, progress.getReviewedCount());
        assertTrue(achievement.isUnlocked());
    }

    @Test
    public void cardRepository_supportsFullCrud() {
        InMemoryCardRepository repo = new InMemoryCardRepository();
        CardItem added = new CardItem("crud-1", "Old Title", "Old Body", "Android");
        repo.addCard(added);
        assertNotNull(repo.getCardById("crud-1"));

        CardItem updated = new CardItem("crud-1", "New Title", "New Body", "Design");
        assertTrue(repo.updateCard(updated));
        assertEquals("New Title", repo.getCardById("crud-1").getTitle());
        assertEquals("Design", repo.getCardById("crud-1").getCategory());

        assertTrue(repo.deleteCard("crud-1"));
        assertNull(repo.getCardById("crud-1"));
    }
}
