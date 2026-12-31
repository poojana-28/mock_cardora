package com.cardora.app.data.local;

import android.database.sqlite.SQLiteException;
import android.util.Log;

import androidx.annotation.NonNull;

/**
 * Wraps local SQLite operations with safe {@link SQLiteException} handling so
 * transient storage errors or missing data degrade gracefully instead of crashing.
 */
public final class SafeDbExecutor {

    private static final String TAG = "CardoraDB";

    public interface DbOperation<T> {
        T run();
    }

    private SafeDbExecutor() {
        // Prevent instantiation
    }

    public static <T> T queryOrDefault(@NonNull String operationName, @NonNull DbOperation<T> op, T fallback) {
        try {
            return op.run();
        } catch (SQLiteException e) {
            Log.e(TAG, "SQLite error during " + operationName, e);
            return fallback;
        }
    }
}
