package com.cardora.app;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import com.cardora.app.data.model.QuizQuestion;
import com.cardora.app.data.model.QuizSession;

import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Unit tests verifying quiz scoring, answer validation, double-answer protection,
 * accuracy calculation, and independent multi-session state.
 */
public class QuizSessionTest {

    private List<QuizQuestion> sampleQuestions() {
        return Arrays.asList(
                new QuizQuestion("q1", "Indian", "Festival of Lights?", "Holi", "Diwali", "Onam", "Bihu", 1, "Diwali", "Easy"),
                new QuizQuestion("q2", "Japanese", "Cherry blossom viewing?", "Hanami", "Obon", "Setsubun", "Tsukimi", 0, "Hanami", "Easy"),
                new QuizQuestion("q3", "African", "Ghanaian royal cloth?", "Adire", "Kente", "Kitenge", "Bogolan", 1, "Kente", "Easy")
        );
    }

    @Test
    public void submitAnswer_scoresCorrectAndWrongAndBlocksDoubleSubmit() {
        QuizSession session = new QuizSession(sampleQuestions());

        assertTrue(session.submitAnswer(1));   // correct
        assertFalse(session.submitAnswer(1));  // blocked double submit
        assertEquals(1, session.getCorrectCount());
        assertEquals(0, session.getWrongCount());

        assertTrue(session.advance());
        assertFalse(session.submitAnswer(3));  // wrong
        assertEquals(1, session.getCorrectCount());
        assertEquals(1, session.getWrongCount());

        assertTrue(session.advance());
        assertTrue(session.submitAnswer(1));   // correct
        assertFalse(session.advance());        // quiz complete
        assertTrue(session.isFinished());
        assertEquals(2, session.getCorrectCount());
        assertEquals(1, session.getWrongCount());
        assertEquals(67, session.getAccuracyPercentage());
    }

    @Test(expected = IllegalArgumentException.class)
    public void submitAnswer_rejectsOutOfBoundsOption() {
        QuizSession session = new QuizSession(sampleQuestions());
        session.submitAnswer(4);
    }

    @Test
    public void separateSessions_trackIndependentScoresAndHandleEmptyList() {
        QuizSession first = new QuizSession(sampleQuestions());
        first.submitAnswer(1);
        assertEquals(1, first.getCorrectCount());

        QuizSession second = new QuizSession(sampleQuestions());
        assertEquals(0, second.getCorrectCount());
        assertEquals(0, second.getWrongCount());
        assertFalse(second.isFinished());

        QuizSession empty = new QuizSession(Collections.emptyList());
        assertEquals(0, empty.getAccuracyPercentage());
    }
}
