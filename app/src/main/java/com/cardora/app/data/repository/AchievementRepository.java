package com.cardora.app.data.repository;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.cardora.app.data.local.CardoraDbContract.AchievementsTable;
import com.cardora.app.data.local.CardoraDbHelper;
import com.cardora.app.data.model.Achievement;
import com.cardora.app.data.model.AchievementEvaluator;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * SQLite repository managing learner milestone achievements offline.
 */
public class AchievementRepository {

    private final CardoraDbHelper dbHelper;

    public AchievementRepository(@NonNull CardoraDbHelper dbHelper) {
        this.dbHelper = Objects.requireNonNull(dbHelper, "dbHelper must not be null");
    }

    @NonNull
    public List<Achievement> getAllAchievements() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        List<Achievement> list = new ArrayList<>();
        try (Cursor cursor = db.query(
                AchievementsTable.TABLE_NAME,
                null,
                null,
                null,
                null,
                null,
                AchievementsTable.COL_UNLOCKED + " DESC, " + AchievementsTable.COL_TARGET_COUNT + " ASC"
        )) {
            while (cursor.moveToNext()) {
                list.add(fromCursor(cursor));
            }
        }
        return list;
    }

    @Nullable
    public Achievement getAchievementById(@NonNull String id) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        try (Cursor cursor = db.query(
                AchievementsTable.TABLE_NAME,
                null,
                AchievementsTable.COL_ID + " = ?",
                new String[]{id},
                null,
                null,
                null
        )) {
            if (cursor.moveToFirst()) {
                return fromCursor(cursor);
            }
        }
        return null;
    }

    public boolean unlockAchievement(@NonNull String id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(AchievementsTable.COL_UNLOCKED, 1);
        values.put(AchievementsTable.COL_UNLOCKED_AT, System.currentTimeMillis());
        return db.update(
                AchievementsTable.TABLE_NAME,
                values,
                AchievementsTable.COL_ID + " = ? AND " + AchievementsTable.COL_UNLOCKED + " = 0",
                new String[]{id}
        ) > 0;
    }

    public int getUnlockedCount() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        try (Cursor cursor = db.rawQuery(
                "SELECT COUNT(*) FROM " + AchievementsTable.TABLE_NAME
                        + " WHERE " + AchievementsTable.COL_UNLOCKED + " = 1",
                null
        )) {
            if (cursor.moveToFirst()) {
                return cursor.getInt(0);
            }
        }
        return 0;
    }

    /**
     * Evaluates all achievement milestones against real progress and unlocks any newly
     * qualified badges. Returns the list of badges unlocked during this call.
     */
    @NonNull
    public List<Achievement> evaluateAndUnlockAll(
            int reviewedCards,
            int totalCards,
            int bookmarkCount,
            int completedQuizzes,
            int completedChallenges
    ) {
        List<String> qualifiedIds = AchievementEvaluator.getQualifiedAchievementIds(
                reviewedCards, totalCards, bookmarkCount, completedQuizzes, completedChallenges
        );
        List<Achievement> newlyUnlocked = new ArrayList<>();
        for (String id : qualifiedIds) {
            if (unlockAchievement(id)) {
                Achievement badge = getAchievementById(id);
                if (badge != null) {
                    newlyUnlocked.add(badge);
                }
            }
        }
        return newlyUnlocked;
    }

    @NonNull
    private Achievement fromCursor(@NonNull Cursor cursor) {
        return new Achievement(
                cursor.getString(cursor.getColumnIndexOrThrow(AchievementsTable.COL_ID)),
                cursor.getString(cursor.getColumnIndexOrThrow(AchievementsTable.COL_TITLE)),
                cursor.getString(cursor.getColumnIndexOrThrow(AchievementsTable.COL_DESCRIPTION)),
                cursor.getInt(cursor.getColumnIndexOrThrow(AchievementsTable.COL_TARGET_COUNT)),
                cursor.getInt(cursor.getColumnIndexOrThrow(AchievementsTable.COL_UNLOCKED)) == 1,
                cursor.getLong(cursor.getColumnIndexOrThrow(AchievementsTable.COL_UNLOCKED_AT))
        );
    }
}
