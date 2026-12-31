package com.cardora.app.data.local;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.cardora.app.data.local.CardoraDbContract.AchievementsTable;
import com.cardora.app.data.local.CardoraDbContract.BookmarksTable;
import com.cardora.app.data.local.CardoraDbContract.CategoriesTable;
import com.cardora.app.data.local.CardoraDbContract.FlashcardsTable;
import com.cardora.app.data.local.CardoraDbContract.ProgressTable;
import com.cardora.app.data.local.CardoraDbContract.QuizQuestionsTable;
import com.cardora.app.data.local.CardoraDbContract.ScoresTable;

/**
 * SQLiteOpenHelper managing Cardora's offline database schema, foreign keys,
 * version upgrades, and initial seed initialization.
 */
public class CardoraDbHelper extends SQLiteOpenHelper {

    public CardoraDbHelper(@NonNull Context context) {
        super(context.getApplicationContext(), CardoraDbContract.DATABASE_NAME, null, CardoraDbContract.DATABASE_VERSION);
    }

    /**
     * Constructor allowing custom or in-memory database names for isolated tests.
     */
    public CardoraDbHelper(@NonNull Context context, @Nullable String databaseName, int version) {
        super(context, databaseName, null, version);
    }

    @Override
    public void onConfigure(@NonNull SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }

    @Override
    public void onCreate(@NonNull SQLiteDatabase db) {
        db.execSQL(CategoriesTable.SQL_CREATE);
        db.execSQL(FlashcardsTable.SQL_CREATE);
        db.execSQL(BookmarksTable.SQL_CREATE);
        db.execSQL(QuizQuestionsTable.SQL_CREATE);
        db.execSQL(ScoresTable.SQL_CREATE);
        db.execSQL(ProgressTable.SQL_CREATE);
        db.execSQL(AchievementsTable.SQL_CREATE);
        DatabaseSeeder.seed(db);
    }

    @Override
    public void onUpgrade(@NonNull SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            db.execSQL("ALTER TABLE " + FlashcardsTable.TABLE_NAME
                    + " ADD COLUMN " + FlashcardsTable.COL_EXPLANATION + " TEXT NOT NULL DEFAULT ''");
            db.execSQL("ALTER TABLE " + FlashcardsTable.TABLE_NAME
                    + " ADD COLUMN " + FlashcardsTable.COL_IMAGE_RES + " TEXT NOT NULL DEFAULT 'ic_culture_heritage'");
        }
        if (oldVersion < 3) {
            db.execSQL("ALTER TABLE " + QuizQuestionsTable.TABLE_NAME
                    + " ADD COLUMN " + QuizQuestionsTable.COL_DIFFICULTY + " TEXT NOT NULL DEFAULT 'Medium'");
        }
        // Ensure all tables exist and idempotently seed new cultural flashcards.
        db.execSQL(CategoriesTable.SQL_CREATE);
        db.execSQL(FlashcardsTable.SQL_CREATE);
        db.execSQL(BookmarksTable.SQL_CREATE);
        db.execSQL(QuizQuestionsTable.SQL_CREATE);
        db.execSQL(ScoresTable.SQL_CREATE);
        db.execSQL(ProgressTable.SQL_CREATE);
        db.execSQL(AchievementsTable.SQL_CREATE);
        DatabaseSeeder.seed(db);
    }
}
