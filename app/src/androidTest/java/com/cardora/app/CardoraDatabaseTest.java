package com.cardora.app;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import android.content.Context;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import com.cardora.app.data.local.CardoraDbHelper;
import com.cardora.app.data.model.CardItem;
import com.cardora.app.data.model.Category;
import com.cardora.app.data.model.QuizQuestion;
import com.cardora.app.data.model.StudyProgress;
import com.cardora.app.data.repository.AchievementRepository;
import com.cardora.app.data.repository.BookmarkRepository;
import com.cardora.app.data.repository.CategoryRepository;
import com.cardora.app.data.repository.ProgressRepository;
import com.cardora.app.data.repository.QuizRepository;
import com.cardora.app.data.repository.SqliteCardRepository;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Instrumented SQLite tests verifying schema initialization, seeding, foreign-key
 * cascades, and CRUD operations across all 7 Cardora repositories.
 */
@RunWith(AndroidJUnit4.class)
public class CardoraDatabaseTest {

    private CardoraDbHelper dbHelper;
    private SqliteCardRepository cardRepo;
    private CategoryRepository categoryRepo;
    private BookmarkRepository bookmarkRepo;
    private QuizRepository quizRepo;
    private ProgressRepository progressRepo;
    private AchievementRepository achievementRepo;

    @Before
    public void setUp() {
        Context context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        // null name creates a clean isolated in-memory SQLite database per test
        dbHelper = new CardoraDbHelper(context, null, 1);
        cardRepo = new SqliteCardRepository(dbHelper);
        categoryRepo = new CategoryRepository(dbHelper);
        bookmarkRepo = new BookmarkRepository(dbHelper);
        quizRepo = new QuizRepository(dbHelper);
        progressRepo = new ProgressRepository(dbHelper);
        achievementRepo = new AchievementRepository(dbHelper);
    }

    @After
    public void tearDown() {
        dbHelper.close();
    }

    @Test
    public void initialSeed_populatesCoreTables() {
        assertEquals(6, categoryRepo.getAllCategories().size());
        assertEquals(42, cardRepo.getCardCount());
        assertTrue(quizRepo.getAllQuestions().size() >= 3);
        assertTrue(achievementRepo.getAllAchievements().size() >= 4);
    }

    @Test
    public void flashcardsAndBookmarks_supportCrudAndCascadeDelete() {
        CardItem card = new CardItem("test-card-1", "SQLite Test", "Offline persistence", "Android");
        cardRepo.addCard(card);
        assertNotNull(cardRepo.getCardById("test-card-1"));

        assertTrue(bookmarkRepo.toggleBookmark("test-card-1"));
        assertTrue(bookmarkRepo.isBookmarked("test-card-1"));

        CardItem updated = new CardItem("test-card-1", "SQLite Updated", "Updated note", "Design");
        assertTrue(cardRepo.updateCard(updated));
        assertEquals("SQLite Updated", cardRepo.getCardById("test-card-1").getTitle());

        // Deleting card should cascade-delete its bookmark
        assertTrue(cardRepo.deleteCard("test-card-1"));
        assertNull(cardRepo.getCardById("test-card-1"));
        assertFalse(bookmarkRepo.isBookmarked("test-card-1"));
    }

    @Test
    public void categoriesQuizScoresProgressAndAchievements_persistReliably() {
        // Categories CRUD
        Category custom = new Category("cat-custom", "Testing", "QA & verification", "#7C3AED");
        categoryRepo.addCategory(custom);
        assertNotNull(categoryRepo.getCategoryById("cat-custom"));
        assertTrue(categoryRepo.deleteCategory("cat-custom"));

        // Quiz Questions & Scores
        QuizQuestion question = new QuizQuestion(
                "q-test", "Android", "Does SQLite work offline?",
                "Yes", "No", "Only on Wi-Fi", "Never", 0, "SQLite is embedded on device."
        );
        quizRepo.addQuestion(question);
        assertTrue(quizRepo.getQuestionsByCategory("Android").size() >= 1);
        quizRepo.recordScore("Android", 3, 3);
        assertEquals(1, quizRepo.getScoreCount());
        assertEquals(100, quizRepo.getAllScores().get(0).getPercentage());

        // Progress
        assertEquals(1, progressRepo.incrementReviewed("Android"));
        progressRepo.upsertProgress(new StudyProgress("Design", 2, 1, System.currentTimeMillis()));
        assertEquals(3, progressRepo.getTotalReviewedCount());

        // Achievements
        assertTrue(achievementRepo.unlockAchievement("ach-first-review"));
        assertFalse(achievementRepo.unlockAchievement("ach-first-review"));
        assertEquals(1, achievementRepo.getUnlockedCount());
    }
}
