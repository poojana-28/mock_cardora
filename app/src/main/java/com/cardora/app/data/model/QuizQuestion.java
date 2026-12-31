package com.cardora.app.data.model;

import androidx.annotation.NonNull;

import java.util.Objects;

/**
 * Domain model representing a multiple-choice quiz question stored offline.
 */
public class QuizQuestion {

    private final String id;
    private final String category;
    private final String question;
    private final String optionA;
    private final String optionB;
    private final String optionC;
    private final String optionD;
    private final int correctOptionIndex;
    private final String explanation;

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

    public int getCorrectOptionIndex() {
        return correctOptionIndex;
    }

    @NonNull
    public String getExplanation() {
        return explanation;
    }

    public boolean isCorrect(int selectedIndex) {
        return selectedIndex == correctOptionIndex;
    }
}
