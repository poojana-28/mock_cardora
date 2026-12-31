package com.cardora.app;

import static org.junit.Assert.assertEquals;

import com.cardora.app.data.model.ProfileStats;

import org.junit.Test;

/**
 * Unit tests verifying Profile statistics derivation, accuracy calculation,
 * overall learning progress percentage, and zero/clamping edge cases.
 */
public class ProfileStatsTest {

    @Test
    public void profileStats_calculatesIncorrectAccuracyAndProgressAccurately() {
        ProfileStats stats = new ProfileStats(21, 42, 3, 14, 20, 5);

        assertEquals(21, stats.getStudiedCards());
        assertEquals(3, stats.getCompletedQuizzes());
        assertEquals(14, stats.getCorrectAnswers());
        assertEquals(6, stats.getIncorrectAnswers());
        assertEquals(70, stats.getAccuracyPercentage());
        assertEquals(50, stats.getOverallProgressPercentage());
        assertEquals(5, stats.getSavedBookmarks());
    }

    @Test
    public void profileStats_handlesZeroAndClampsProgressAtHundred() {
        ProfileStats empty = new ProfileStats(0, 0, 0, 0, 0, 0);
        assertEquals(0, empty.getAccuracyPercentage());
        assertEquals(0, empty.getOverallProgressPercentage());
        assertEquals(0, empty.getIncorrectAnswers());

        ProfileStats overStudied = new ProfileStats(100, 42, 1, 5, 5, 2);
        assertEquals(100, overStudied.getOverallProgressPercentage());
        assertEquals(100, overStudied.getAccuracyPercentage());
        assertEquals(0, overStudied.getIncorrectAnswers());
    }
}
