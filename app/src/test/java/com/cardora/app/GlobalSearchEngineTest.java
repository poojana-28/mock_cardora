package com.cardora.app;

import static org.junit.Assert.assertTrue;

import com.cardora.app.data.local.CulturalArticlesData;
import com.cardora.app.data.local.CulturalSeedData;
import com.cardora.app.data.local.GlobalSearchEngine;
import com.cardora.app.data.model.GlobalSearchResult;
import com.cardora.app.data.model.GlobalSearchResult.Type;

import org.junit.Test;

import java.util.List;

/**
 * Unit tests verifying unified Global Search across flashcards, categories,
 * cultural facts, and learning articles plus empty/no-match query handling.
 */
public class GlobalSearchEngineTest {

    @Test
    public void emptyOrBlankQuery_returnsNoResults() {
        List<GlobalSearchResult> empty = GlobalSearchEngine.search(
                "",
                CulturalSeedData.getCategories(),
                CulturalSeedData.getFlashcards(),
                CulturalArticlesData.getArticles()
        );
        List<GlobalSearchResult> blank = GlobalSearchEngine.search(
                "   ",
                CulturalSeedData.getCategories(),
                CulturalSeedData.getFlashcards(),
                CulturalArticlesData.getArticles()
        );
        assertTrue(empty.isEmpty());
        assertTrue(blank.isEmpty());
    }

    @Test
    public void query_returnsFlashcardsCategoriesFactsAndArticles() {
        List<GlobalSearchResult> diwali = GlobalSearchEngine.search(
                "diwali",
                CulturalSeedData.getCategories(),
                CulturalSeedData.getFlashcards(),
                CulturalArticlesData.getArticles()
        );
        assertTrue(containsType(diwali, Type.FLASHCARD));
        assertTrue(containsType(diwali, Type.ARTICLE));
        assertTrue(containsType(diwali, Type.CULTURAL_FACT));

        List<GlobalSearchResult> indian = GlobalSearchEngine.search(
                "indian",
                CulturalSeedData.getCategories(),
                CulturalSeedData.getFlashcards(),
                CulturalArticlesData.getArticles()
        );
        assertTrue(containsType(indian, Type.CATEGORY));
    }

    @Test
    public void nonMatchingQuery_returnsEmptyList() {
        List<GlobalSearchResult> results = GlobalSearchEngine.search(
                "zzznomatch999",
                CulturalSeedData.getCategories(),
                CulturalSeedData.getFlashcards(),
                CulturalArticlesData.getArticles()
        );
        assertTrue(results.isEmpty());
    }

    private boolean containsType(List<GlobalSearchResult> results, Type target) {
        for (GlobalSearchResult result : results) {
            if (result.getType() == target) return true;
        }
        return false;
    }
}
