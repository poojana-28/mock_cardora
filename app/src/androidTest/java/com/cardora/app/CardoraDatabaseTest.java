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
        assertEquals(42, quizRepo.getQuestionCount());
        assertTrue(quizRepo.getQuestionsByDifficulty("Easy").size() >= 6);
        assertTrue(quizRepo.getQuestionsByDifficulty("Medium").size() >= 6);
        assertTrue(quizRepo.getQuestionsByDifficulty("Hard").size() >= 6);
        assertTrue(quizRepo.getQuestionsByCategoryAndDifficulty("Indian", "Easy").size() >= 2);
        assertEquals(8, achievementRepo.getAllAchievements().size());
        // Evaluate unlocks earned milestones automatically
        assertEquals(2, achievementRepo.evaluateAndUnlockAll(1, 42, 0, 1, 0).size());
        assertEquals(2, achievementRepo.getUnlockedCount());
        // Repeating evaluation does not re-unlock already earned badges
        assertEquals(0, achievementRepo.evaluateAndUnlockAll(1, 42, 0, 1, 0).size());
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
    public void bookmarks_surviveDatabaseCloseAndReopen() {
        Context context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        String dbName = "cardora_restart_test.db";
        context.deleteDatabase(dbName);

        CardoraDbHelper firstSession = new CardoraDbHelper(context, dbName, 3);
        BookmarkRepository firstBookmarks = new BookmarkRepository(firstSession);
        assertTrue(firstBookmarks.toggleBookmark("cul-in-01"));
        assertTrue(firstBookmarks.toggleBookmark("cul-jp-01"));
        assertEquals(2, firstBookmarks.getBookmarkCount());
        firstSession.close();

        // Simulate app restart with a brand-new SQLiteOpenHelper instance
        CardoraDbHelper secondSession = new CardoraDbHelper(context, dbName, 3);
        BookmarkRepository secondBookmarks = new BookmarkRepository(secondSession);
        assertTrue(secondBookmarks.isBookmarked("cul-in-01"));
        assertTrue(secondBookmarks.isBookmarked("cul-jp-01"));
        assertEquals(2, secondBookmarks.getBookmarkCount());

        // Remove bookmark, restart again, verify removal persisted
        assertTrue(secondBookmarks.removeBookmark("cul-in-01"));
        secondSession.close();

        CardoraDbHelper thirdSession = new CardoraDbHelper(context, dbName, 3);
        BookmarkRepository thirdBookmarks = new BookmarkRepository(thirdSession);
        assertFalse(thirdBookmarks.isBookmarked("cul-in-01"));
        assertTrue(thirdBookmarks.isBookmarked("cul-jp-01"));
        assertEquals(1, thirdBookmarks.getBookmarkCount());
        thirdSession.close();

        context.deleteDatabase(dbName);
    }

    @Test
    public void allOfflineData_survivesFullDatabaseRestart() {
        Context context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        String dbName = "cardora_full_restart_test.db";
        context.deleteDatabase(dbName);

        CardoraDbHelper s1 = new CardoraDbHelper(context, dbName, 4);
        new SqliteCardRepository(s1).addCard(new CardItem("off-1", "Offline Q", "Offline A", "Indian", "Stored locally", "ic_culture_food"));
        new BookmarkRepository(s1).toggleBookmark("off-1");
        new QuizRepository(s1).recordScore("Easy", 3, 3);
        new ProgressRepository(s1).incrementReviewed("Indian");
        new AchievementRepository(s1).evaluateAndUnlockAll(1, 43, 1, 1, 0);
        s1.close();

        // Reopen brand-new DB helper to simulate cold app restart with no network
        CardoraDbHelper s2 = new CardoraDbHelper(context, dbName, 4);
        assertNotNull(new SqliteCardRepository(s2).getCardById("off-1"));
        assertTrue(new BookmarkRepository(s2).isBookmarked("off-1"));
        assertEquals(1, new QuizRepository(s2).getScoreCount());
        assertEquals(1, new ProgressRepository(s2).getTotalReviewedCount());
        assertTrue(new AchievementRepository(s2).getUnlockedCount() >= 2);
        s2.close();

        context.deleteDatabase(dbName);
    }

    @Test
    public void categoriesQuizScoresProgressAndAchievements_persistReliably() {
        // Verify SQLite LIKE search across question, answer, category, and empty result
        assertEquals(1, cardRepo.searchCards("Festival of Lights", "All").size());
        assertEquals(1, cardRepo.searchCards("kintsugi", "Japanese").size());
        assertEquals(0, cardRepo.searchCards("kintsugi", "African").size());
        assertEquals(7, cardRepo.searchCards("african", "African").size());
        assertEquals(8, cardRepo.searchCards("african", "All").size());

        // Verify SQLite multi-session score history & aggregate accuracy
        quizRepo.recordScore("Easy", 8, 10);
        quizRepo.recordScore("Medium", 6, 10);
        assertEquals(2, quizRepo.getScoreCount());
        assertEquals(14, quizRepo.getTotalCorrectAnswers());
        assertEquals(20, quizRepo.getTotalQuestionsAnswered());
        assertEquals(70, quizRepo.getOverallAccuracyPercentage());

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
