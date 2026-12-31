package com.cardora.app.data.local;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;

import androidx.annotation.NonNull;

import com.cardora.app.data.local.CardoraDbContract.AchievementsTable;
import com.cardora.app.data.local.CardoraDbContract.CategoriesTable;
import com.cardora.app.data.local.CardoraDbContract.FlashcardsTable;
import com.cardora.app.data.local.CardoraDbContract.QuizQuestionsTable;

/**
 * Provides idempotent initial seed data so Cardora works offline from first launch.
 */
public final class DatabaseSeeder {

    private DatabaseSeeder() {
        // Prevent instantiation
    }

    public static void seed(@NonNull SQLiteDatabase db) {
        long now = System.currentTimeMillis();
        db.beginTransaction();
        try {
            seedCategories(db);
            seedFlashcards(db, now);
            seedQuizQuestions(db);
            seedAchievements(db);
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
    }

    private static void seedCategories(@NonNull SQLiteDatabase db) {
        insertCategory(db, "cat-getting-started", "Getting Started", "Intro cards and workspace basics.", "#4338CA");
        insertCategory(db, "cat-design", "Design", "Material Design 3 tokens, typography, and layout.", "#7C3AED");
        insertCategory(db, "cat-android", "Android", "Core native Android architecture and APIs.", "#9333EA");
    }

    private static void insertCategory(
            @NonNull SQLiteDatabase db,
            @NonNull String id,
            @NonNull String name,
            @NonNull String description,
            @NonNull String colorHex
    ) {
        ContentValues values = new ContentValues();
        values.put(CategoriesTable.COL_ID, id);
        values.put(CategoriesTable.COL_NAME, name);
        values.put(CategoriesTable.COL_DESCRIPTION, description);
        values.put(CategoriesTable.COL_COLOR_HEX, colorHex);
        db.insertWithOnConflict(CategoriesTable.TABLE_NAME, null, values, SQLiteDatabase.CONFLICT_IGNORE);
    }

    private static void seedFlashcards(@NonNull SQLiteDatabase db, long now) {
        insertCard(db, "welcome-1", "Welcome to Cardora",
                "Your clean native Android foundation with offline SQLite storage is ready.",
                "Getting Started", now + 4);
        insertCard(db, "card-2", "What is Material 3?",
                "Google's adaptable design system built on color tokens, typography, and shapes.",
                "Design", now + 3);
        insertCard(db, "card-3", "Why use ViewModel?",
                "Holds UI state across configuration changes like screen rotation.",
                "Android", now + 2);
        insertCard(db, "card-4", "What does Repository do?",
                "Abstracts data sources so UI code stays decoupled from storage details.",
                "Android", now + 1);
    }

    private static void insertCard(
            @NonNull SQLiteDatabase db,
            @NonNull String id,
            @NonNull String title,
            @NonNull String subtitle,
            @NonNull String category,
            long createdAt
    ) {
        ContentValues values = new ContentValues();
        values.put(FlashcardsTable.COL_ID, id);
        values.put(FlashcardsTable.COL_TITLE, title);
        values.put(FlashcardsTable.COL_SUBTITLE, subtitle);
        values.put(FlashcardsTable.COL_CATEGORY, category);
        values.put(FlashcardsTable.COL_CREATED_AT, createdAt);
        db.insertWithOnConflict(FlashcardsTable.TABLE_NAME, null, values, SQLiteDatabase.CONFLICT_IGNORE);
    }

    private static void seedQuizQuestions(@NonNull SQLiteDatabase db) {
        insertQuestion(db, "quiz-1", "Android",
                "Which component survives configuration changes like screen rotation?",
                "Activity", "ViewModel", "Intent", "BroadcastReceiver", 1,
                "ViewModel retains UI-related data across Activity recreation.");
        insertQuestion(db, "quiz-2", "Design",
                "Which Material 3 token defines the soft lavender-tinted background for secondary buttons?",
                "colorPrimary", "colorSecondaryContainer", "colorError", "colorOutline", 1,
                "colorSecondaryContainer provides tonal surfaces for secondary actions and chips.");
        insertQuestion(db, "quiz-3", "Android",
                "Which class manages SQLite schema creation and version upgrades natively?",
                "SQLiteOpenHelper", "SharedPreferences", "LayoutInflater", "RecyclerView", 0,
                "SQLiteOpenHelper handles onCreate, onUpgrade, and connection lifecycle.");
    }

    private static void insertQuestion(
            @NonNull SQLiteDatabase db,
            @NonNull String id,
            @NonNull String category,
            @NonNull String question,
            @NonNull String a,
            @NonNull String b,
            @NonNull String c,
            @NonNull String d,
            int correctIndex,
            @NonNull String explanation
    ) {
        ContentValues values = new ContentValues();
        values.put(QuizQuestionsTable.COL_ID, id);
        values.put(QuizQuestionsTable.COL_CATEGORY, category);
        values.put(QuizQuestionsTable.COL_QUESTION, question);
        values.put(QuizQuestionsTable.COL_OPTION_A, a);
        values.put(QuizQuestionsTable.COL_OPTION_B, b);
        values.put(QuizQuestionsTable.COL_OPTION_C, c);
        values.put(QuizQuestionsTable.COL_OPTION_D, d);
        values.put(QuizQuestionsTable.COL_CORRECT_INDEX, correctIndex);
        values.put(QuizQuestionsTable.COL_EXPLANATION, explanation);
        db.insertWithOnConflict(QuizQuestionsTable.TABLE_NAME, null, values, SQLiteDatabase.CONFLICT_IGNORE);
    }

    private static void seedAchievements(@NonNull SQLiteDatabase db) {
        insertAchievement(db, "ach-first-review", "First Review", "Review your first flashcard in Learn.", 1);
        insertAchievement(db, "ach-five-cards", "Deck Builder", "Create or collect 5 flashcards.", 5);
        insertAchievement(db, "ach-quiz-master", "Quiz Starter", "Complete your first offline quiz.", 1);
        insertAchievement(db, "ach-bookmarker", "Curator", "Bookmark 2 important flashcards.", 2);
    }

    private static void insertAchievement(
            @NonNull SQLiteDatabase db,
            @NonNull String id,
            @NonNull String title,
            @NonNull String description,
            int targetCount
    ) {
        ContentValues values = new ContentValues();
        values.put(AchievementsTable.COL_ID, id);
        values.put(AchievementsTable.COL_TITLE, title);
        values.put(AchievementsTable.COL_DESCRIPTION, description);
        values.put(AchievementsTable.COL_TARGET_COUNT, targetCount);
        values.put(AchievementsTable.COL_UNLOCKED, 0);
        values.put(AchievementsTable.COL_UNLOCKED_AT, 0L);
        db.insertWithOnConflict(AchievementsTable.TABLE_NAME, null, values, SQLiteDatabase.CONFLICT_IGNORE);
    }
}
