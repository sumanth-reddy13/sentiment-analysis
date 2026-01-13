package com.example.sentiment_analysis.Controllers;

import com.example.sentiment_analysis.Services.SentimentAnalysisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SentimentAnalysisController {

    @Autowired
    SentimentAnalysisService sentimentAnalysisService;

    @GetMapping("/sentiment/{text}")
    public String analyzeSentiment(@PathVariable("text") String text) {
        return sentimentAnalysisService.analyzeSentiment(text);
    }
}
