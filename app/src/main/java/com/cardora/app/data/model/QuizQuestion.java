package com.cardora.app.data.model;

import androidx.annotation.NonNull;

import java.util.Objects;

/**
 * Domain model representing a multiple-choice cultural quiz question stored offline.
 * Includes 4 distinct options, correct option index (0..3), explanation, and difficulty level.
 */
public class QuizQuestion {

    public static final String DIFFICULTY_EASY = "Easy";
    public static final String DIFFICULTY_MEDIUM = "Medium";
    public static final String DIFFICULTY_HARD = "Hard";

    private final String id;
    private final String category;
    private final String question;
    private final String optionA;
    private final String optionB;
    private final String optionC;
    private final String optionD;
    private final int correctOptionIndex;
    private final String explanation;
    private final String difficulty;

    public QuizQuestion(
            @NonNull String id,
            @NonNull String category,
            @NonNull String question,
            @NonNull String optionA,
            @NonNull String optionB,
            @NonNull String optionC,
            @NonNull String optionD,
            int correctOptionIndex,
            @NonNull String explanation
    ) {
        this(id, category, question, optionA, optionB, optionC, optionD, correctOptionIndex, explanation, DIFFICULTY_MEDIUM);
    }

    public QuizQuestion(
            @NonNull String id,
            @NonNull String category,
            @NonNull String question,
            @NonNull String optionA,
            @NonNull String optionB,
            @NonNull String optionC,
            @NonNull String optionD,
            int correctOptionIndex,
            @NonNull String explanation,
            @NonNull String difficulty
    ) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.category = Objects.requireNonNull(category, "category must not be null");
        this.question = Objects.requireNonNull(question, "question must not be null");
        this.optionA = Objects.requireNonNull(optionA, "optionA must not be null");
        this.optionB = Objects.requireNonNull(optionB, "optionB must not be null");
        this.optionC = Objects.requireNonNull(optionC, "optionC must not be null");
        this.optionD = Objects.requireNonNull(optionD, "optionD must not be null");
        if (correctOptionIndex < 0 || correctOptionIndex > 3) {
            throw new IllegalArgumentException("correctOptionIndex must be between 0 and 3");
        }
        this.correctOptionIndex = correctOptionIndex;
        this.explanation = Objects.requireNonNull(explanation, "explanation must not be null");
        this.difficulty = Objects.requireNonNull(difficulty, "difficulty must not be null");
    }

    @NonNull
    public String getId() {
        return id;
    }

    @NonNull
    public String getCategory() {
        return category;
    }

    @NonNull
    public String getQuestion() {
        return question;
    }

    @NonNull
    public String getOptionA() {
        return optionA;
    }

    @NonNull
    public String getOptionB() {
        return optionB;
    }

    @NonNull
    public String getOptionC() {
        return optionC;
    }

    @NonNull
    public String getOptionD() {
        return optionD;
    }

    @NonNull
    public String getOptionAt(int index) {
        switch (index) {
            case 0: return optionA;
            case 1: return optionB;
            case 2: return optionC;
            case 3: return optionD;
            default: throw new IllegalArgumentException("Option index out of range: " + index);
        }
    }

    public int getCorrectOptionIndex() {
        return correctOptionIndex;
    }

    @NonNull
    public String getExplanation() {
        return explanation;
    }

    @NonNull
    public String getDifficulty() {
        return difficulty;
    }

    public boolean isCorrect(int selectedIndex) {
        return selectedIndex == correctOptionIndex;
    }
}
