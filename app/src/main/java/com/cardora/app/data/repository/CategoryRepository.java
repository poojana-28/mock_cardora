package com.cardora.app.data.repository;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.cardora.app.data.local.CardoraDbContract.CategoriesTable;
import com.cardora.app.data.local.CardoraDbHelper;
import com.cardora.app.data.model.Category;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * SQLite repository providing CRUD operations for Cardora categories.
 */
public class CategoryRepository {

    private final CardoraDbHelper dbHelper;

    public CategoryRepository(@NonNull CardoraDbHelper dbHelper) {
        this.dbHelper = Objects.requireNonNull(dbHelper, "dbHelper must not be null");
    }

    @NonNull
    public List<Category> getAllCategories() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        List<Category> list = new ArrayList<>();
        try (Cursor cursor = db.query(
                CategoriesTable.TABLE_NAME,
                null,
                null,
                null,
                null,
                null,
                CategoriesTable.COL_NAME + " ASC"
        )) {
            while (cursor.moveToNext()) {
                list.add(fromCursor(cursor));
            }
        }
        return list;
    }

    @Nullable
    public Category getCategoryById(@NonNull String id) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        try (Cursor cursor = db.query(
                CategoriesTable.TABLE_NAME,
                null,
                CategoriesTable.COL_ID + " = ?",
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

    public long addCategory(@NonNull Category category) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(CategoriesTable.COL_ID, category.getId());
        values.put(CategoriesTable.COL_NAME, category.getName());
        values.put(CategoriesTable.COL_DESCRIPTION, category.getDescription());
        values.put(CategoriesTable.COL_COLOR_HEX, category.getColorHex());
        return db.insertWithOnConflict(CategoriesTable.TABLE_NAME, null, values, SQLiteDatabase.CONFLICT_REPLACE);
    }

    public boolean updateCategory(@NonNull Category category) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(CategoriesTable.COL_NAME, category.getName());
        values.put(CategoriesTable.COL_DESCRIPTION, category.getDescription());
        values.put(CategoriesTable.COL_COLOR_HEX, category.getColorHex());
        return db.update(CategoriesTable.TABLE_NAME, values, CategoriesTable.COL_ID + " = ?", new String[]{category.getId()}) > 0;
    }

    public boolean deleteCategory(@NonNull String id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        return db.delete(CategoriesTable.TABLE_NAME, CategoriesTable.COL_ID + " = ?", new String[]{id}) > 0;
    }

    @NonNull
    private Category fromCursor(@NonNull Cursor cursor) {
        return new Category(
                cursor.getString(cursor.getColumnIndexOrThrow(CategoriesTable.COL_ID)),
                cursor.getString(cursor.getColumnIndexOrThrow(CategoriesTable.COL_NAME)),
                cursor.getString(cursor.getColumnIndexOrThrow(CategoriesTable.COL_DESCRIPTION)),
                cursor.getString(cursor.getColumnIndexOrThrow(CategoriesTable.COL_COLOR_HEX))
        );
    }
}
