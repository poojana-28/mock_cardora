package com.cardora.app.data.local;

import androidx.annotation.NonNull;

import com.cardora.app.data.model.CardItem;
import com.cardora.app.data.model.Category;
import com.cardora.app.data.model.CulturalArticle;
import com.cardora.app.data.model.GlobalSearchResult;
import com.cardora.app.data.model.GlobalSearchResult.Type;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/**
 * Pure Java unified search engine spanning flashcards, categories,
 * cultural facts, and learning articles.
 */
public final class GlobalSearchEngine {

    private GlobalSearchEngine() {
        // Prevent instantiation
    }

    @NonNull
    public static List<GlobalSearchResult> search(
            @NonNull String rawQuery,
            @NonNull List<Category> categories,
            @NonNull List<CardItem> flashcards,
            @NonNull List<CulturalArticle> articles
    ) {
        String query = rawQuery.trim().toLowerCase(Locale.ROOT);
        if (query.isEmpty()) {
            return Collections.emptyList();
        }

        List<GlobalSearchResult> results = new ArrayList<>();

        // 1. Categories
        for (Category cat : categories) {
            if (contains(cat.getName(), query) || contains(cat.getDescription(), query)) {
                results.add(new GlobalSearchResult(
                        Type.CATEGORY,
                        cat.getId(),
                        cat.getName(),
                        cat.getDescription(),
                        cat.getName()
                ));
            }
        }

        // 2. Flashcards
        for (CardItem card : flashcards) {
            if (contains(card.getTitle(), query)
                    || contains(card.getSubtitle(), query)
                    || contains(card.getExplanation(), query)
                    || contains(card.getCategory(), query)) {
                results.add(new GlobalSearchResult(
                        Type.FLASHCARD,
                        card.getId(),
                        card.getTitle(),
                        card.getSubtitle(),
                        card.getCategory()
                ));
            }
        }

        // 3. Learning Articles & Cultural Facts
        for (CulturalArticle article : articles) {
            if (contains(article.getTitle(), query)
                    || contains(article.getSummary(), query)
                    || contains(article.getBody(), query)
                    || contains(article.getCountry(), query)
                    || contains(article.getTopic(), query)) {
                results.add(new GlobalSearchResult(
                        Type.ARTICLE,
                        article.getId(),
                        article.getTitle(),
                        article.getSummary(),
                        article.getCountry()
                ));
            }
            if (contains(article.getInterestingFact(), query)) {
                results.add(new GlobalSearchResult(
                        Type.CULTURAL_FACT,
                        article.getId() + "-fact",
                        article.getInterestingFact(),
                        article.getTitle(),
                        article.getCountry()
                ));
            }
        }

        return results;
    }

    private static boolean contains(@NonNull String value, @NonNull String normalizedQuery) {
        return value.toLowerCase(Locale.ROOT).contains(normalizedQuery);
    }
}
