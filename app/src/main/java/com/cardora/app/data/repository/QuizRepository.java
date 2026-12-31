package com.cardora.app.data.repository;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import androidx.annotation.NonNull;

import com.cardora.app.data.local.CardoraDbContract.QuizQuestionsTable;
import com.cardora.app.data.local.CardoraDbContract.ScoresTable;
import com.cardora.app.data.local.CardoraDbHelper;
import com.cardora.app.data.model.QuizQuestion;
import com.cardora.app.data.model.QuizScore;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * SQLite repository managing quiz questions and recorded quiz scores offline.
 */
public class QuizRepository {

    private final CardoraDbHelper dbHelper;

    public QuizRepository(@NonNull CardoraDbHelper dbHelper) {
        this.dbHelper = Objects.requireNonNull(dbHelper, "dbHelper must not be null");
    }

    @NonNull
    public List<QuizQuestion> getAllQuestions() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        List<QuizQuestion> list = new ArrayList<>();
        try (Cursor cursor = db.query(QuizQuestionsTable.TABLE_NAME, null, null, null, null, null, null)) {
            while (cursor.moveToNext()) {
                list.add(questionFromCursor(cursor));
            }
        }
        return list;
    }

    @NonNull
    public List<QuizQuestion> getQuestionsByCategory(@NonNull String category) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        List<QuizQuestion> list = new ArrayList<>();
        try (Cursor cursor = db.query(
                QuizQuestionsTable.TABLE_NAME,
                null,
                QuizQuestionsTable.COL_CATEGORY + " = ? COLLATE NOCASE",
                new String[]{category},
                null,
                null,
                null
        )) {
            while (cursor.moveToNext()) {
                list.add(questionFromCursor(cursor));
            }
        }
        return list;
    }

    @NonNull
    public List<QuizQuestion> getQuestionsByDifficulty(@NonNull String difficulty) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        List<QuizQuestion> list = new ArrayList<>();
        try (Cursor cursor = db.query(
                QuizQuestionsTable.TABLE_NAME,
                null,
                QuizQuestionsTable.COL_DIFFICULTY + " = ? COLLATE NOCASE",
                new String[]{difficulty},
                null,
                null,
                null
        )) {
            while (cursor.moveToNext()) {
                list.add(questionFromCursor(cursor));
            }
        }
        return list;
    }

    @NonNull
    public List<QuizQuestion> getQuestionsByCategoryAndDifficulty(
            @NonNull String category,
            @NonNull String difficulty
    ) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        List<QuizQuestion> list = new ArrayList<>();
        try (Cursor cursor = db.query(
                QuizQuestionsTable.TABLE_NAME,
                null,
                QuizQuestionsTable.COL_CATEGORY + " = ? COLLATE NOCASE AND "
                        + QuizQuestionsTable.COL_DIFFICULTY + " = ? COLLATE NOCASE",
                new String[]{category, difficulty},
                null,
                null,
                null
        )) {
            while (cursor.moveToNext()) {
                list.add(questionFromCursor(cursor));
            }
        }
        return list;
    }

    public int getQuestionCount() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        try (Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + QuizQuestionsTable.TABLE_NAME, null)) {
            if (cursor.moveToFirst()) {
                return cursor.getInt(0);
            }
        }
        return 0;
    }

    public long addQuestion(@NonNull QuizQuestion question) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(QuizQuestionsTable.COL_ID, question.getId());
        values.put(QuizQuestionsTable.COL_CATEGORY, question.getCategory());
        values.put(QuizQuestionsTable.COL_QUESTION, question.getQuestion());
        values.put(QuizQuestionsTable.COL_OPTION_A, question.getOptionA());
        values.put(QuizQuestionsTable.COL_OPTION_B, question.getOptionB());
        values.put(QuizQuestionsTable.COL_OPTION_C, question.getOptionC());
        values.put(QuizQuestionsTable.COL_OPTION_D, question.getOptionD());
        values.put(QuizQuestionsTable.COL_CORRECT_INDEX, question.getCorrectOptionIndex());
        values.put(QuizQuestionsTable.COL_EXPLANATION, question.getExplanation());
        values.put(QuizQuestionsTable.COL_DIFFICULTY, question.getDifficulty());
        return db.insertWithOnConflict(QuizQuestionsTable.TABLE_NAME, null, values, SQLiteDatabase.CONFLICT_REPLACE);
    }

    public boolean deleteQuestion(@NonNull String id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        return db.delete(QuizQuestionsTable.TABLE_NAME, QuizQuestionsTable.COL_ID + " = ?", new String[]{id}) > 0;
    }

    public long recordScore(@NonNull String category, int correctCount, int totalQuestions) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(ScoresTable.COL_CATEGORY, category);
        values.put(ScoresTable.COL_CORRECT_COUNT, correctCount);
        values.put(ScoresTable.COL_TOTAL_QUESTIONS, totalQuestions);
        values.put(ScoresTable.COL_TAKEN_AT, System.currentTimeMillis());
        return db.insert(ScoresTable.TABLE_NAME, null, values);
    }

    @NonNull
    public List<QuizScore> getAllScores() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        List<QuizScore> list = new ArrayList<>();
        try (Cursor cursor = db.query(
                ScoresTable.TABLE_NAME,
                null,
                null,
                null,
                null,
                null,
                ScoresTable.COL_TAKEN_AT + " DESC"
        )) {
            while (cursor.moveToNext()) {
                list.add(new QuizScore(
                        cursor.getLong(cursor.getColumnIndexOrThrow(ScoresTable.COL_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(ScoresTable.COL_CATEGORY)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(ScoresTable.COL_CORRECT_COUNT)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(ScoresTable.COL_TOTAL_QUESTIONS)),
                        cursor.getLong(cursor.getColumnIndexOrThrow(ScoresTable.COL_TAKEN_AT))
                ));
            }
        }
        return list;
    }

    public int getScoreCount() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        try (Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + ScoresTable.TABLE_NAME, null)) {
            if (cursor.moveToFirst()) {
                return cursor.getInt(0);
            }
        }
        return 0;
    }

    public int getTotalCorrectAnswers() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        try (Cursor cursor = db.rawQuery(
                "SELECT COALESCE(SUM(" + ScoresTable.COL_CORRECT_COUNT + "), 0) FROM " + ScoresTable.TABLE_NAME,
                null
        )) {
            if (cursor.moveToFirst()) {
                return cursor.getInt(0);
            }
        }
        return 0;
    }

    public int getTotalQuestionsAnswered() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        try (Cursor cursor = db.rawQuery(
                "SELECT COALESCE(SUM(" + ScoresTable.COL_TOTAL_QUESTIONS + "), 0) FROM " + ScoresTable.TABLE_NAME,
                null
        )) {
            if (cursor.moveToFirst()) {
                return cursor.getInt(0);
            }
        }
        return 0;
    }

    public int getOverallAccuracyPercentage() {
        int total = getTotalQuestionsAnswered();
        if (total == 0) return 0;
        return Math.round((getTotalCorrectAnswers() * 100f) / total);
    }

    public void clearScores() {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.delete(ScoresTable.TABLE_NAME, null, null);
    }

    @NonNull
    private QuizQuestion questionFromCursor(@NonNull Cursor cursor) {
        int diffIdx = cursor.getColumnIndex(QuizQuestionsTable.COL_DIFFICULTY);
        String difficulty = diffIdx >= 0 ? cursor.getString(diffIdx) : QuizQuestion.DIFFICULTY_MEDIUM;
        return new QuizQuestion(
                cursor.getString(cursor.getColumnIndexOrThrow(QuizQuestionsTable.COL_ID)),
                cursor.getString(cursor.getColumnIndexOrThrow(QuizQuestionsTable.COL_CATEGORY)),
                cursor.getString(cursor.getColumnIndexOrThrow(QuizQuestionsTable.COL_QUESTION)),
                cursor.getString(cursor.getColumnIndexOrThrow(QuizQuestionsTable.COL_OPTION_A)),
                cursor.getString(cursor.getColumnIndexOrThrow(QuizQuestionsTable.COL_OPTION_B)),
                cursor.getString(cursor.getColumnIndexOrThrow(QuizQuestionsTable.COL_OPTION_C)),
                cursor.getString(cursor.getColumnIndexOrThrow(QuizQuestionsTable.COL_OPTION_D)),
                cursor.getInt(cursor.getColumnIndexOrThrow(QuizQuestionsTable.COL_CORRECT_INDEX)),
                cursor.getString(cursor.getColumnIndexOrThrow(QuizQuestionsTable.COL_EXPLANATION)),
                difficulty == null || difficulty.isEmpty() ? QuizQuestion.DIFFICULTY_MEDIUM : difficulty
        );
    }
}
