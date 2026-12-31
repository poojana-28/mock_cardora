package com.cardora.app.data.repository;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.cardora.app.core.constants.AppConstants;
import com.cardora.app.data.local.CardoraDbContract.FlashcardsTable;
import com.cardora.app.data.local.CardoraDbHelper;
import com.cardora.app.data.local.SafeDbExecutor;
import com.cardora.app.data.model.CardItem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Offline-first SQLite implementation of {@link CardRepository} with safe error handling.
 */
public class SqliteCardRepository implements CardRepository {

    private final CardoraDbHelper dbHelper;

    public SqliteCardRepository(@NonNull CardoraDbHelper dbHelper) {
        this.dbHelper = Objects.requireNonNull(dbHelper, "dbHelper must not be null");
    }

    @NonNull
    @Override
    public List<CardItem> getAllCards() {
        return SafeDbExecutor.queryOrDefault("getAllCards", () -> {
            SQLiteDatabase db = dbHelper.getReadableDatabase();
            List<CardItem> result = new ArrayList<>();
            try (Cursor cursor = db.query(
                    FlashcardsTable.TABLE_NAME,
                    null,
                    null,
                    null,
                    null,
                    null,
                    FlashcardsTable.COL_CREATED_AT + " DESC"
            )) {
                while (cursor.moveToNext()) {
                    result.add(fromCursor(cursor));
                }
            }
            return result;
        }, Collections.emptyList());
    }

    @NonNull
    @Override
    public List<CardItem> getCardsByCategory(@NonNull String category) {
        if (AppConstants.CATEGORY_ALL.equalsIgnoreCase(category)) {
            return getAllCards();
        }
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        List<CardItem> result = new ArrayList<>();
        try (Cursor cursor = db.query(
                FlashcardsTable.TABLE_NAME,
                null,
                FlashcardsTable.COL_CATEGORY + " = ? COLLATE NOCASE",
                new String[]{category},
                null,
                null,
                FlashcardsTable.COL_CREATED_AT + " DESC"
        )) {
            while (cursor.moveToNext()) {
                result.add(fromCursor(cursor));
            }
        }
        return result;
    }

    @NonNull
    @Override
    public List<CardItem> searchCards(@NonNull String query, @NonNull String category) {
        String trimmed = query.trim();
        if (trimmed.isEmpty()) {
            return getCardsByCategory(category);
        }
        String pattern = "%" + trimmed + "%";
        boolean isAll = AppConstants.CATEGORY_ALL.equalsIgnoreCase(category);
        String selection = "("
                + FlashcardsTable.COL_TITLE + " LIKE ? COLLATE NOCASE OR "
                + FlashcardsTable.COL_SUBTITLE + " LIKE ? COLLATE NOCASE OR "
                + FlashcardsTable.COL_CATEGORY + " LIKE ? COLLATE NOCASE OR "
                + FlashcardsTable.COL_EXPLANATION + " LIKE ? COLLATE NOCASE"
                + ")"
                + (isAll ? "" : " AND " + FlashcardsTable.COL_CATEGORY + " = ? COLLATE NOCASE");

        String[] selectionArgs = isAll
                ? new String[]{pattern, pattern, pattern, pattern}
                : new String[]{pattern, pattern, pattern, pattern, category};

        SQLiteDatabase db = dbHelper.getReadableDatabase();
        List<CardItem> result = new ArrayList<>();
        try (Cursor cursor = db.query(
                FlashcardsTable.TABLE_NAME,
                null,
                selection,
                selectionArgs,
                null,
                null,
                FlashcardsTable.COL_CREATED_AT + " DESC"
        )) {
            while (cursor.moveToNext()) {
                result.add(fromCursor(cursor));
            }
        }
        return result;
    }

    @Nullable
    @Override
    public CardItem getCardById(@NonNull String id) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        try (Cursor cursor = db.query(
                FlashcardsTable.TABLE_NAME,
                null,
                FlashcardsTable.COL_ID + " = ?",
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

    @Override
    public void addCard(@NonNull CardItem card) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(FlashcardsTable.COL_ID, card.getId());
        values.put(FlashcardsTable.COL_TITLE, card.getTitle());
        values.put(FlashcardsTable.COL_SUBTITLE, card.getSubtitle());
        values.put(FlashcardsTable.COL_CATEGORY, card.getCategory());
        values.put(FlashcardsTable.COL_EXPLANATION, card.getExplanation());
        values.put(FlashcardsTable.COL_IMAGE_RES, card.getImageResName());
        values.put(FlashcardsTable.COL_CREATED_AT, System.currentTimeMillis());
        db.insertWithOnConflict(FlashcardsTable.TABLE_NAME, null, values, SQLiteDatabase.CONFLICT_REPLACE);
    }

    @Override
    public boolean updateCard(@NonNull CardItem card) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(FlashcardsTable.COL_TITLE, card.getTitle());
        values.put(FlashcardsTable.COL_SUBTITLE, card.getSubtitle());
        values.put(FlashcardsTable.COL_CATEGORY, card.getCategory());
        values.put(FlashcardsTable.COL_EXPLANATION, card.getExplanation());
        values.put(FlashcardsTable.COL_IMAGE_RES, card.getImageResName());
        int rows = db.update(
                FlashcardsTable.TABLE_NAME,
                values,
                FlashcardsTable.COL_ID + " = ?",
                new String[]{card.getId()}
        );
        return rows > 0;
    }

    @Override
    public boolean deleteCard(@NonNull String id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int rows = db.delete(
                FlashcardsTable.TABLE_NAME,
                FlashcardsTable.COL_ID + " = ?",
                new String[]{id}
        );
        return rows > 0;
    }

    @Override
    public int getCardCount() {
        return SafeDbExecutor.queryOrDefault("getCardCount", () -> {
            SQLiteDatabase db = dbHelper.getReadableDatabase();
            try (Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + FlashcardsTable.TABLE_NAME, null)) {
                if (cursor.moveToFirst()) {
                    return cursor.getInt(0);
                }
            }
            return 0;
        }, 0);
    }

    @NonNull
    private CardItem fromCursor(@NonNull Cursor cursor) {
        int expIdx = cursor.getColumnIndex(FlashcardsTable.COL_EXPLANATION);
        int imgIdx = cursor.getColumnIndex(FlashcardsTable.COL_IMAGE_RES);
        String explanation = expIdx >= 0 ? cursor.getString(expIdx) : "";
        String imageRes = imgIdx >= 0 ? cursor.getString(imgIdx) : CardItem.DEFAULT_IMAGE_RES;
        return new CardItem(
                cursor.getString(cursor.getColumnIndexOrThrow(FlashcardsTable.COL_ID)),
                cursor.getString(cursor.getColumnIndexOrThrow(FlashcardsTable.COL_TITLE)),
                cursor.getString(cursor.getColumnIndexOrThrow(FlashcardsTable.COL_SUBTITLE)),
                cursor.getString(cursor.getColumnIndexOrThrow(FlashcardsTable.COL_CATEGORY)),
                explanation == null ? "" : explanation,
                imageRes == null || imageRes.isEmpty() ? CardItem.DEFAULT_IMAGE_RES : imageRes
        );
    }
}
