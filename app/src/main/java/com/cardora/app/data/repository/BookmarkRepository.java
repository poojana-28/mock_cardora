package com.cardora.app.data.repository;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import androidx.annotation.NonNull;

import com.cardora.app.data.local.CardoraDbContract.BookmarksTable;
import com.cardora.app.data.local.CardoraDbHelper;
import com.cardora.app.data.local.SafeDbExecutor;
import com.cardora.app.data.model.Bookmark;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * SQLite repository providing CRUD and toggle operations for flashcard bookmarks.
 */
public class BookmarkRepository {

    private final CardoraDbHelper dbHelper;

    public BookmarkRepository(@NonNull CardoraDbHelper dbHelper) {
        this.dbHelper = Objects.requireNonNull(dbHelper, "dbHelper must not be null");
    }

    @NonNull
    public List<Bookmark> getAllBookmarks() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        List<Bookmark> list = new ArrayList<>();
        try (Cursor cursor = db.query(
                BookmarksTable.TABLE_NAME,
                null,
                null,
                null,
                null,
                null,
                BookmarksTable.COL_CREATED_AT + " DESC"
        )) {
            while (cursor.moveToNext()) {
                list.add(new Bookmark(
                        cursor.getLong(cursor.getColumnIndexOrThrow(BookmarksTable.COL_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(BookmarksTable.COL_CARD_ID)),
                        cursor.getLong(cursor.getColumnIndexOrThrow(BookmarksTable.COL_CREATED_AT))
                ));
            }
        }
        return list;
    }

    public boolean isBookmarked(@NonNull String cardId) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        try (Cursor cursor = db.query(
                BookmarksTable.TABLE_NAME,
                new String[]{BookmarksTable.COL_ID},
                BookmarksTable.COL_CARD_ID + " = ?",
                new String[]{cardId},
                null,
                null,
                null
        )) {
            return cursor.moveToFirst();
        }
    }

    public long addBookmark(@NonNull String cardId) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(BookmarksTable.COL_CARD_ID, cardId);
        values.put(BookmarksTable.COL_CREATED_AT, System.currentTimeMillis());
        return db.insertWithOnConflict(BookmarksTable.TABLE_NAME, null, values, SQLiteDatabase.CONFLICT_IGNORE);
    }

    public boolean removeBookmark(@NonNull String cardId) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        return db.delete(BookmarksTable.TABLE_NAME, BookmarksTable.COL_CARD_ID + " = ?", new String[]{cardId}) > 0;
    }

    /**
     * Toggles a bookmark and returns the new bookmarked state.
     */
    public boolean toggleBookmark(@NonNull String cardId) {
        if (isBookmarked(cardId)) {
            removeBookmark(cardId);
            return false;
        } else {
            addBookmark(cardId);
            return true;
        }
    }

    @NonNull
    public Set<String> getBookmarkedCardIds() {
        Set<String> ids = new HashSet<>();
        for (Bookmark bookmark : getAllBookmarks()) {
            ids.add(bookmark.getCardId());
        }
        return ids;
    }

    public int getBookmarkCount() {
        return SafeDbExecutor.queryOrDefault("getBookmarkCount", () -> {
            SQLiteDatabase db = dbHelper.getReadableDatabase();
            try (Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + BookmarksTable.TABLE_NAME, null)) {
                if (cursor.moveToFirst()) {
                    return cursor.getInt(0);
                }
            }
            return 0;
        }, 0);
    }
}
