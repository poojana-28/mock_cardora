package com.cardora.app.data.model;

import androidx.annotation.NonNull;

import java.util.List;
import java.util.Objects;

/**
 * Pure Java scoring & answer-validation engine for a single quiz session.
 * Prevents double-answering, tracks correct/incorrect counts, and computes accuracy.
 */
public class QuizSession {

    private final List<QuizQuestion> questions;
    private int currentIndex = 0;
    private int correctCount = 0;
    private int wrongCount = 0;
    private boolean currentAnswered = false;
    private int selectedOptionIndex = -1;
    private boolean finished = false;

    public QuizSession(@NonNull List<QuizQuestion> questions) {
        this.questions = Objects.requireNonNull(questions, "questions must not be null");
    }

    public int getTotalQuestions() {
        return questions.size();
    }

    public int getCurrentIndex() {
        return currentIndex;
    }

    public int getCorrectCount() {
        return correctCount;
    }

    public int getWrongCount() {
        return wrongCount;
    }

    public int getAnsweredCount() {
        return correctCount + wrongCount;
    }

    public boolean isCurrentAnswered() {
        return currentAnswered;
    }

    public int getSelectedOptionIndex() {
        return selectedOptionIndex;
    }

    public boolean isFinished() {
        return finished;
    }

    @NonNull
    public QuizQuestion getCurrentQuestion() {
        return questions.get(currentIndex);
    }

    /**
     * Validates and submits an answer for the current question.
     *
     * @return true if the answer was accepted and correct; false if wrong or already answered.
     */
    public boolean submitAnswer(int optionIndex) {
        if (questions.isEmpty() || finished || currentAnswered) {
            return false;
        }
        if (optionIndex < 0 || optionIndex > 3) {
            throw new IllegalArgumentException("Option index must be between 0 and 3");
        }
        currentAnswered = true;
        selectedOptionIndex = optionIndex;
        boolean correct = getCurrentQuestion().isCorrect(optionIndex);
        if (correct) {
            correctCount++;
        } else {
            wrongCount++;
        }
        return correct;
    }

    /**
     * Advances to the next question or marks the session finished.
     *
     * @return true if moved to another question, false if quiz is now complete.
     */
    public boolean advance() {
        if (currentIndex + 1 < questions.size()) {
            currentIndex++;
            currentAnswered = false;
            selectedOptionIndex = -1;
            return true;
        }
        finished = true;
        return false;
    }

    public int getAccuracyPercentage() {
        int total = questions.size();
        if (total == 0) return 0;
        return Math.round((correctCount * 100f) / total);
    }
}
