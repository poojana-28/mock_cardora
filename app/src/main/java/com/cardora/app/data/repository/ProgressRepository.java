package com.cardora.app.data.repository;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.cardora.app.data.local.CardoraDbContract.ProgressTable;
import com.cardora.app.data.local.CardoraDbHelper;
import com.cardora.app.data.local.SafeDbExecutor;
import com.cardora.app.data.model.StudyProgress;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * SQLite repository tracking offline study progress across categories.
 */
public class ProgressRepository {

    private final CardoraDbHelper dbHelper;

    public ProgressRepository(@NonNull CardoraDbHelper dbHelper) {
        this.dbHelper = Objects.requireNonNull(dbHelper, "dbHelper must not be null");
    }

    @Nullable
    public StudyProgress getProgress(@NonNull String category) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        try (Cursor cursor = db.query(
                ProgressTable.TABLE_NAME,
                null,
                ProgressTable.COL_CATEGORY + " = ?",
                new String[]{category},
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

    @NonNull
    public List<StudyProgress> getAllProgress() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        List<StudyProgress> list = new ArrayList<>();
        try (Cursor cursor = db.query(ProgressTable.TABLE_NAME, null, null, null, null, null, null)) {
            while (cursor.moveToNext()) {
                list.add(fromCursor(cursor));
            }
        }
        return list;
    }

    public void upsertProgress(@NonNull StudyProgress progress) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(ProgressTable.COL_CATEGORY, progress.getCategory());
        values.put(ProgressTable.COL_REVIEWED_COUNT, progress.getReviewedCount());
        values.put(ProgressTable.COL_MASTERED_COUNT, progress.getMasteredCount());
        values.put(ProgressTable.COL_LAST_STUDIED_AT, progress.getLastStudiedAt());
        db.insertWithOnConflict(ProgressTable.TABLE_NAME, null, values, SQLiteDatabase.CONFLICT_REPLACE);
    }

    public int incrementReviewed(@NonNull String category) {
        StudyProgress existing = getProgress(category);
        int nextReviewed = (existing == null ? 0 : existing.getReviewedCount()) + 1;
        int mastered = existing == null ? 0 : existing.getMasteredCount();
        upsertProgress(new StudyProgress(category, nextReviewed, mastered, System.currentTimeMillis()));
        return nextReviewed;
    }

    public int getTotalReviewedCount() {
        return SafeDbExecutor.queryOrDefault("getTotalReviewedCount", () -> {
            SQLiteDatabase db = dbHelper.getReadableDatabase();
            try (Cursor cursor = db.rawQuery(
                    "SELECT COALESCE(SUM(" + ProgressTable.COL_REVIEWED_COUNT + "), 0) FROM " + ProgressTable.TABLE_NAME,
                    null
            )) {
                if (cursor.moveToFirst()) {
                    return cursor.getInt(0);
                }
            }
            return 0;
        }, 0);
    }

    @NonNull
    private StudyProgress fromCursor(@NonNull Cursor cursor) {
        return new StudyProgress(
                cursor.getString(cursor.getColumnIndexOrThrow(ProgressTable.COL_CATEGORY)),
                cursor.getInt(cursor.getColumnIndexOrThrow(ProgressTable.COL_REVIEWED_COUNT)),
                cursor.getInt(cursor.getColumnIndexOrThrow(ProgressTable.COL_MASTERED_COUNT)),
                cursor.getLong(cursor.getColumnIndexOrThrow(ProgressTable.COL_LAST_STUDIED_AT))
        );
    }
}
