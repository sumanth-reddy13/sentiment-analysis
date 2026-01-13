package com.example.sentiment_analysis.Config;

public final class Config {
    private Config() {}

    public static String getGoogleApiKey() {
        String key = System.getenv("GOOGLE_API_KEY");
        if (key == null || key.isBlank()) {
            throw new IllegalStateException("GOOGLE_API_KEY is missing.");
        }
        return key;
    }
}