package com.example.sentiment_analysis.Enums;

public enum Sentiment {
    NEGATIVE("NEGATIVE"),
    NEUTRAL("NEUTRAL"),
    POSITIVE("POSITIVE");

    private final String sentiment;

    Sentiment(String sentiment) {
        this.sentiment = sentiment;
    }

    public String getString() {
        return sentiment;
    }
}
