package com.cardora.app;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import com.cardora.app.data.local.CardoraDbContract;
import com.cardora.app.data.local.CardoraDbContract.AchievementsTable;
import com.cardora.app.data.local.CardoraDbContract.BookmarksTable;
import com.cardora.app.data.local.CardoraDbContract.CategoriesTable;
import com.cardora.app.data.local.CardoraDbContract.FlashcardsTable;
import com.cardora.app.data.local.CardoraDbContract.ProgressTable;
import com.cardora.app.data.local.CardoraDbContract.QuizQuestionsTable;
import com.cardora.app.data.local.CardoraDbContract.ScoresTable;

import org.junit.Test;

/**
 * Unit tests verifying Cardora's SQLite contract version and CREATE TABLE DDL.
 */
public class CardoraDbContractTest {

    @Test
    public void databaseMetadata_matchesExpectedVersionAndName() {
        assertEquals("cardora.db", CardoraDbContract.DATABASE_NAME);
        assertEquals(4, CardoraDbContract.DATABASE_VERSION);
    }

    @Test
    public void allSevenTables_defineValidCreateStatements() {
        assertTrue(CategoriesTable.SQL_CREATE.contains("CREATE TABLE IF NOT EXISTS categories"));
        assertTrue(FlashcardsTable.SQL_CREATE.contains("CREATE TABLE IF NOT EXISTS flashcards"));
        assertTrue(BookmarksTable.SQL_CREATE.contains("ON DELETE CASCADE"));
        assertTrue(QuizQuestionsTable.SQL_CREATE.contains("CREATE TABLE IF NOT EXISTS quiz_questions"));
        assertTrue(ScoresTable.SQL_CREATE.contains("CREATE TABLE IF NOT EXISTS scores"));
        assertTrue(ProgressTable.SQL_CREATE.contains("CREATE TABLE IF NOT EXISTS progress"));
        assertTrue(AchievementsTable.SQL_CREATE.contains("CREATE TABLE IF NOT EXISTS achievements"));
    }
}
