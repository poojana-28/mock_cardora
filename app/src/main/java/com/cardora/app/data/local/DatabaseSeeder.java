package com.cardora.app.data.local;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;

import androidx.annotation.NonNull;

import com.cardora.app.data.local.CardoraDbContract.AchievementsTable;
import com.cardora.app.data.local.CardoraDbContract.CategoriesTable;
import com.cardora.app.data.local.CardoraDbContract.FlashcardsTable;
import com.cardora.app.data.local.CardoraDbContract.QuizQuestionsTable;
import com.cardora.app.data.model.CardItem;
import com.cardora.app.data.model.Category;

import java.util.List;

/**
 * Provides idempotent initial seed data so Cardora works offline from first launch
 * with 42 curated cultural flashcards across 6 global regions.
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
        for (Category category : CulturalSeedData.getCategories()) {
            ContentValues values = new ContentValues();
            values.put(CategoriesTable.COL_ID, category.getId());
            values.put(CategoriesTable.COL_NAME, category.getName());
            values.put(CategoriesTable.COL_DESCRIPTION, category.getDescription());
            values.put(CategoriesTable.COL_COLOR_HEX, category.getColorHex());
            db.insertWithOnConflict(CategoriesTable.TABLE_NAME, null, values, SQLiteDatabase.CONFLICT_IGNORE);
        }
    }

    private static void seedFlashcards(@NonNull SQLiteDatabase db, long now) {
        List<CardItem> cards = CulturalSeedData.getFlashcards();
        for (int i = 0; i < cards.size(); i++) {
            CardItem card = cards.get(i);
            ContentValues values = new ContentValues();
            values.put(FlashcardsTable.COL_ID, card.getId());
            values.put(FlashcardsTable.COL_TITLE, card.getTitle());
            values.put(FlashcardsTable.COL_SUBTITLE, card.getSubtitle());
            values.put(FlashcardsTable.COL_CATEGORY, card.getCategory());
            values.put(FlashcardsTable.COL_EXPLANATION, card.getExplanation());
            values.put(FlashcardsTable.COL_IMAGE_RES, card.getImageResName());
            values.put(FlashcardsTable.COL_CREATED_AT, now + (cards.size() - i));
            db.insertWithOnConflict(FlashcardsTable.TABLE_NAME, null, values, SQLiteDatabase.CONFLICT_IGNORE);
        }
    }

    private static void seedQuizQuestions(@NonNull SQLiteDatabase db) {
        insertQuestion(db, "quiz-1", "Indian",
                "Which Indian festival is celebrated as the Festival of Lights?",
                "Holi", "Diwali", "Onam", "Bihu", 1,
                "Diwali celebrates the triumph of light over darkness with clay oil lamps and rangoli.");
        insertQuestion(db, "quiz-2", "Japanese",
                "Which Japanese art repairs broken pottery with gold-dusted lacquer?",
                "Origami", "Ikebana", "Kintsugi", "Kabuki", 2,
                "Kintsugi highlights repaired cracks with gold, celebrating history and wabi-sabi.");
        insertQuestion(db, "quiz-3", "African",
                "Which brightly woven strip-cloth from Ghana is associated with Akan royalty?",
                "Kente", "Tartan", "Kimono", "Sari", 0,
                "Kente cloth uses vibrant geometric weaves where each color carries symbolic meaning.");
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
        insertAchievement(db, "ach-first-review", "First Review", "Review your first cultural flashcard in Learn.", 1);
        insertAchievement(db, "ach-five-cards", "World Explorer", "Collect 43 or more flashcards in your deck.", 43);
        insertAchievement(db, "ach-quiz-master", "Quiz Starter", "Complete your first offline cultural quiz.", 1);
        insertAchievement(db, "ach-bookmarker", "Curator", "Bookmark 2 favorite cultural flashcards.", 2);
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
