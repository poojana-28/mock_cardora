package com.cardora.app;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import com.cardora.app.core.constants.AppConstants;
import com.cardora.app.data.local.CulturalArticlesData;
import com.cardora.app.data.model.CulturalArticle;

import org.junit.Test;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Unit tests verifying Cardora's offline cultural articles library,
 * metadata completeness, and country/topic filtering.
 */
public class CulturalArticlesDataTest {

    @Test
    public void articles_areCompleteAndCoverAllCountriesAndTopics() {
        List<CulturalArticle> articles = CulturalArticlesData.getArticles();
        assertEquals(12, articles.size());

        Set<String> ids = new HashSet<>();
        for (CulturalArticle article : articles) {
            assertTrue("Duplicate article id: " + article.getId(), ids.add(article.getId()));
            assertFalse(article.getTitle().trim().isEmpty());
            assertFalse(article.getSummary().trim().isEmpty());
            assertFalse(article.getBody().trim().isEmpty());
            assertFalse(article.getInterestingFact().trim().isEmpty());
            assertTrue(article.getReadTimeMinutes() >= 1);
        }

        for (String country : Arrays.asList("Indian", "Japanese", "Chinese", "African", "European", "American")) {
            assertEquals(2, CulturalArticlesData.filterArticles(country, CulturalArticlesData.TOPIC_ALL).size());
        }

        for (String topic : Arrays.asList(
                CulturalArticlesData.TOPIC_FESTIVALS,
                CulturalArticlesData.TOPIC_FOOD,
                CulturalArticlesData.TOPIC_CLOTHING,
                CulturalArticlesData.TOPIC_ART,
                CulturalArticlesData.TOPIC_HERITAGE
        )) {
            assertTrue("Expected articles for topic: " + topic,
                    CulturalArticlesData.filterArticles(AppConstants.CATEGORY_ALL, topic).size() >= 2);
        }
    }

    @Test
    public void filterArticles_supportsCombinedCountryAndTopic() {
        List<CulturalArticle> japaneseArt = CulturalArticlesData.filterArticles("Japanese", CulturalArticlesData.TOPIC_ART);
        assertEquals(1, japaneseArt.size());
        assertEquals("Kintsugi: Beauty in Repair", japaneseArt.get(0).getTitle());

        List<CulturalArticle> americanArt = CulturalArticlesData.filterArticles("American", CulturalArticlesData.TOPIC_ART);
        assertTrue(americanArt.isEmpty());
    }
}
