package com.cardora.app;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import com.cardora.app.data.local.CulturalArticlesData;
import com.cardora.app.data.local.CulturalQuizSeedData;
import com.cardora.app.data.local.CulturalSeedData;
import com.cardora.app.data.local.GlobalSearchEngine;
import com.cardora.app.data.model.ProfileStats;
import com.cardora.app.data.model.QuizSession;

import org.junit.Test;

import java.util.Collections;

/**
 * Unit tests confirming Cardora's core data, search, quiz, and stats logic
 * operate fully offline and handle missing/empty datasets safely.
 */
public class OfflineResilienceTest {

    @Test
    public void allOfflineContentProviders_areNonEmptyWithoutNetwork() {
        assertEquals(6, CulturalSeedData.getCategories().size());
        assertEquals(42, CulturalSeedData.getFlashcards().size());
        assertEquals(42, CulturalQuizSeedData.getQuestions().size());
        assertEquals(12, CulturalArticlesData.getArticles().size());
    }

    @Test
    public void missingOrEmptyDatasets_neverCrashOrProduceInvalidStats() {
        assertTrue(GlobalSearchEngine.search(
                "diwali",
                Collections.emptyList(),
                Collections.emptyList(),
                Collections.emptyList()
        ).isEmpty());

        QuizSession emptyQuiz = new QuizSession(Collections.emptyList());
        assertEquals(0, emptyQuiz.getTotalQuestions());
        assertEquals(0, emptyQuiz.getAccuracyPercentage());
        assertTrue(!emptyQuiz.submitAnswer(0));

        ProfileStats emptyStats = new ProfileStats(0, 0, 0, 0, 0, 0);
        assertEquals(0, emptyStats.getOverallProgressPercentage());
        assertEquals(0, emptyStats.getAccuracyPercentage());
        assertEquals(0, emptyStats.getIncorrectAnswers());
    }
}
