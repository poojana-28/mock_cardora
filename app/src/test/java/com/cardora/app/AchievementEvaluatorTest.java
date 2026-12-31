package com.cardora.app;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import com.cardora.app.data.model.AchievementEvaluator;

import org.junit.Test;

import java.util.List;

/**
 * Unit tests verifying automatic achievement milestone unlocking rules.
 */
public class AchievementEvaluatorTest {

    @Test
    public void zeroProgress_unlocksNoAchievements() {
        List<String> unlocked = AchievementEvaluator.getQualifiedAchievementIds(0, 42, 0, 0, 0);
        assertTrue(unlocked.isEmpty());
    }

    @Test
    public void partialProgress_unlocksOnlyEarnedMilestones() {
        List<String> unlocked = AchievementEvaluator.getQualifiedAchievementIds(10, 42, 2, 1, 0);
        assertTrue(unlocked.contains(AchievementEvaluator.ACH_FIRST_REVIEW));
        assertTrue(unlocked.contains(AchievementEvaluator.ACH_TEN_REVIEWS));
        assertTrue(unlocked.contains(AchievementEvaluator.ACH_BOOKMARKER));
        assertTrue(unlocked.contains(AchievementEvaluator.ACH_QUIZ_STARTER));

        assertFalse(unlocked.contains(AchievementEvaluator.ACH_TWENTY_FIVE_REVIEWS));
        assertFalse(unlocked.contains(AchievementEvaluator.ACH_DECK_BUILDER));
        assertFalse(unlocked.contains(AchievementEvaluator.ACH_MASTER_COLLECTOR));
        assertFalse(unlocked.contains(AchievementEvaluator.ACH_DAILY_CHAMPION));
    }

    @Test
    public void fullProgress_unlocksAllEightAchievements() {
        List<String> unlocked = AchievementEvaluator.getQualifiedAchievementIds(30, 45, 5, 3, 2);
        assertEquals(8, unlocked.size());
    }
}
