package com.cardora.app.data.model;

import androidx.annotation.NonNull;

import java.util.Objects;

/**
 * Offline cultural article, interesting fact, and educational material entry.
 */
public class CulturalArticle {

    private final String id;
    private final String title;
    private final String country;
    private final String topic;
    private final int readTimeMinutes;
    private final String summary;
    private final String body;
    private final String interestingFact;
    private final String imageResName;

    public CulturalArticle(
            @NonNull String id,
            @NonNull String title,
            @NonNull String country,
            @NonNull String topic,
            int readTimeMinutes,
            @NonNull String summary,
            @NonNull String body,
            @NonNull String interestingFact,
            @NonNull String imageResName
    ) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.title = Objects.requireNonNull(title, "title must not be null");
        this.country = Objects.requireNonNull(country, "country must not be null");
        this.topic = Objects.requireNonNull(topic, "topic must not be null");
        this.readTimeMinutes = Math.max(1, readTimeMinutes);
        this.summary = Objects.requireNonNull(summary, "summary must not be null");
        this.body = Objects.requireNonNull(body, "body must not be null");
        this.interestingFact = Objects.requireNonNull(interestingFact, "interestingFact must not be null");
        this.imageResName = Objects.requireNonNull(imageResName, "imageResName must not be null");
    }

    @NonNull public String getId() { return id; }
    @NonNull public String getTitle() { return title; }
    @NonNull public String getCountry() { return country; }
    @NonNull public String getTopic() { return topic; }
    public int getReadTimeMinutes() { return readTimeMinutes; }
    @NonNull public String getSummary() { return summary; }
    @NonNull public String getBody() { return body; }
    @NonNull public String getInterestingFact() { return interestingFact; }
    @NonNull public String getImageResName() { return imageResName; }
}
