package com.cardora.app.data.local;

/**
 * SQLite schema contract defining all table names, column names,
 * and CREATE TABLE statements for Cardora's offline database.
 */
public final class CardoraDbContract {

    public static final String DATABASE_NAME = "cardora.db";
    public static final int DATABASE_VERSION = 4;

    private CardoraDbContract() {
        // Prevent instantiation
    }

    public static final class CategoriesTable {
        public static final String TABLE_NAME = "categories";
        public static final String COL_ID = "id";
        public static final String COL_NAME = "name";
        public static final String COL_DESCRIPTION = "description";
        public static final String COL_COLOR_HEX = "color_hex";

        public static final String SQL_CREATE =
                "CREATE TABLE IF NOT EXISTS " + TABLE_NAME + " ("
                        + COL_ID + " TEXT PRIMARY KEY, "
                        + COL_NAME + " TEXT NOT NULL UNIQUE, "
                        + COL_DESCRIPTION + " TEXT NOT NULL, "
                        + COL_COLOR_HEX + " TEXT NOT NULL"
                        + ");";
    }

    public static final class FlashcardsTable {
        public static final String TABLE_NAME = "flashcards";
        public static final String COL_ID = "id";
        public static final String COL_TITLE = "title";
        public static final String COL_SUBTITLE = "subtitle";
        public static final String COL_CATEGORY = "category";
        public static final String COL_EXPLANATION = "explanation";
        public static final String COL_IMAGE_RES = "image_res";
        public static final String COL_CREATED_AT = "created_at";

        public static final String SQL_CREATE =
                "CREATE TABLE IF NOT EXISTS " + TABLE_NAME + " ("
                        + COL_ID + " TEXT PRIMARY KEY, "
                        + COL_TITLE + " TEXT NOT NULL, "
                        + COL_SUBTITLE + " TEXT NOT NULL, "
                        + COL_CATEGORY + " TEXT NOT NULL, "
                        + COL_EXPLANATION + " TEXT NOT NULL DEFAULT '', "
                        + COL_IMAGE_RES + " TEXT NOT NULL DEFAULT 'ic_culture_heritage', "
                        + COL_CREATED_AT + " INTEGER NOT NULL DEFAULT 0"
                        + ");";
    }

    public static final class BookmarksTable {
        public static final String TABLE_NAME = "bookmarks";
        public static final String COL_ID = "id";
        public static final String COL_CARD_ID = "card_id";
        public static final String COL_CREATED_AT = "created_at";

        public static final String SQL_CREATE =
                "CREATE TABLE IF NOT EXISTS " + TABLE_NAME + " ("
                        + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                        + COL_CARD_ID + " TEXT NOT NULL UNIQUE, "
                        + COL_CREATED_AT + " INTEGER NOT NULL, "
                        + "FOREIGN KEY (" + COL_CARD_ID + ") REFERENCES "
                        + FlashcardsTable.TABLE_NAME + "(" + FlashcardsTable.COL_ID + ") ON DELETE CASCADE"
                        + ");";
    }

    public static final class QuizQuestionsTable {
        public static final String TABLE_NAME = "quiz_questions";
        public static final String COL_ID = "id";
        public static final String COL_CATEGORY = "category";
        public static final String COL_QUESTION = "question";
        public static final String COL_OPTION_A = "option_a";
        public static final String COL_OPTION_B = "option_b";
        public static final String COL_OPTION_C = "option_c";
        public static final String COL_OPTION_D = "option_d";
        public static final String COL_CORRECT_INDEX = "correct_option_index";
        public static final String COL_EXPLANATION = "explanation";
        public static final String COL_DIFFICULTY = "difficulty";

        public static final String SQL_CREATE =
                "CREATE TABLE IF NOT EXISTS " + TABLE_NAME + " ("
                        + COL_ID + " TEXT PRIMARY KEY, "
                        + COL_CATEGORY + " TEXT NOT NULL, "
                        + COL_QUESTION + " TEXT NOT NULL, "
                        + COL_OPTION_A + " TEXT NOT NULL, "
                        + COL_OPTION_B + " TEXT NOT NULL, "
                        + COL_OPTION_C + " TEXT NOT NULL, "
                        + COL_OPTION_D + " TEXT NOT NULL, "
                        + COL_CORRECT_INDEX + " INTEGER NOT NULL, "
                        + COL_EXPLANATION + " TEXT NOT NULL, "
                        + COL_DIFFICULTY + " TEXT NOT NULL DEFAULT 'Medium'"
                        + ");";
    }

    public static final class ScoresTable {
        public static final String TABLE_NAME = "scores";
        public static final String COL_ID = "id";
        public static final String COL_CATEGORY = "category";
        public static final String COL_CORRECT_COUNT = "correct_count";
        public static final String COL_TOTAL_QUESTIONS = "total_questions";
        public static final String COL_TAKEN_AT = "taken_at";

        public static final String SQL_CREATE =
                "CREATE TABLE IF NOT EXISTS " + TABLE_NAME + " ("
                        + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                        + COL_CATEGORY + " TEXT NOT NULL, "
                        + COL_CORRECT_COUNT + " INTEGER NOT NULL, "
                        + COL_TOTAL_QUESTIONS + " INTEGER NOT NULL, "
                        + COL_TAKEN_AT + " INTEGER NOT NULL"
                        + ");";
    }

    public static final class ProgressTable {
        public static final String TABLE_NAME = "progress";
        public static final String COL_CATEGORY = "category";
        public static final String COL_REVIEWED_COUNT = "reviewed_count";
        public static final String COL_MASTERED_COUNT = "mastered_count";
        public static final String COL_LAST_STUDIED_AT = "last_studied_at";

        public static final String SQL_CREATE =
                "CREATE TABLE IF NOT EXISTS " + TABLE_NAME + " ("
                        + COL_CATEGORY + " TEXT PRIMARY KEY, "
                        + COL_REVIEWED_COUNT + " INTEGER NOT NULL DEFAULT 0, "
                        + COL_MASTERED_COUNT + " INTEGER NOT NULL DEFAULT 0, "
                        + COL_LAST_STUDIED_AT + " INTEGER NOT NULL DEFAULT 0"
                        + ");";
    }

    public static final class AchievementsTable {
        public static final String TABLE_NAME = "achievements";
        public static final String COL_ID = "id";
        public static final String COL_TITLE = "title";
        public static final String COL_DESCRIPTION = "description";
        public static final String COL_TARGET_COUNT = "target_count";
        public static final String COL_UNLOCKED = "unlocked";
        public static final String COL_UNLOCKED_AT = "unlocked_at";

        public static final String SQL_CREATE =
                "CREATE TABLE IF NOT EXISTS " + TABLE_NAME + " ("
                        + COL_ID + " TEXT PRIMARY KEY, "
                        + COL_TITLE + " TEXT NOT NULL, "
                        + COL_DESCRIPTION + " TEXT NOT NULL, "
                        + COL_TARGET_COUNT + " INTEGER NOT NULL, "
                        + COL_UNLOCKED + " INTEGER NOT NULL DEFAULT 0, "
                        + COL_UNLOCKED_AT + " INTEGER NOT NULL DEFAULT 0"
                        + ");";
    }
}
