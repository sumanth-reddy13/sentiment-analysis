package com.example.sentiment_analysis.Services;

import com.example.sentiment_analysis.Assistant.ChatAssistant;
import com.example.sentiment_analysis.Config.Config;
import com.example.sentiment_analysis.Enums.Sentiment;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import dev.langchain4j.service.AiServices;
import org.springframework.stereotype.Service;

@Service
public class SentimentAnalysisService {

    ChatModel model = GoogleAiGeminiChatModel.builder()
                        .modelName("gemini-2.5-flash")
                        .apiKey(Config.getGoogleApiKey())
                        .build();

    ChatAssistant assistant = AiServices.create(ChatAssistant.class, model);

    public String analyzeSentiment(String text) {
        Sentiment sentiment = assistant.chat(text);
        return sentiment.getString();
    }
}
