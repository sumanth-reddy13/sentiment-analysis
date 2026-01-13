package com.example.sentiment_analysis.Assistant;

import com.example.sentiment_analysis.Enums.Sentiment;
import dev.langchain4j.service.UserMessage;

public interface ChatAssistant {
    @UserMessage("Text: {{text}}")
    Sentiment chat(String text);
}
