package com.cardora.app;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import com.cardora.app.data.model.DailyChallengeRules;
import com.cardora.app.data.model.QuizQuestion;

import org.junit.Test;

/**
 * Unit tests verifying Daily Cultural Challenge points, bonuses, and
 * strict completion-state guards (no incomplete or duplicate completions).
 */
public class DailyChallengeTest {

    @Test
    public void rewardCalculation_scalesByDifficulty() {
        assertEquals(50, DailyChallengeRules.maxPointsForChallenge(QuizQuestion.DIFFICULTY_EASY, 3));
        assertEquals(100, DailyChallengeRules.maxPointsForChallenge(QuizQuestion.DIFFICULTY_MEDIUM, 3));
        assertEquals(175, DailyChallengeRules.maxPointsForChallenge(QuizQuestion.DIFFICULTY_HARD, 3));

        // 2 correct out of 3 on Medium: 2*20 + 40 bonus = 80
        assertEquals(80, DailyChallengeRules.calculateReward(QuizQuestion.DIFFICULTY_MEDIUM, 2, 3));
        // Clamps out-of-range correctCount safely
        assertEquals(100, DailyChallengeRules.calculateReward(QuizQuestion.DIFFICULTY_MEDIUM, 99, 3));
    }

    @Test
    public void canComplete_blocksIncompleteAndDuplicateCompletions() {
        // Incomplete challenge rejected
        assertFalse(DailyChallengeRules.canComplete(2, 3, false));
        // Empty challenge rejected
        assertFalse(DailyChallengeRules.canComplete(0, 0, false));
        // Completed once rejected on repeat
        assertFalse(DailyChallengeRules.canComplete(3, 3, true));
        // Fully answered and not yet completed is allowed
        assertTrue(DailyChallengeRules.canComplete(3, 3, false));
    }
}
