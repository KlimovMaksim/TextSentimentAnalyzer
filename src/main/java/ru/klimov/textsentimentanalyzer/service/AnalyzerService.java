package ru.klimov.textsentimentanalyzer.service;

import java.util.Map;
import java.util.Set;

public class AnalyzerService {

    private static final Set<String> POSITIVE_WORDS = Set.of(
            "good", "great", "excellent", "amazing", "wonderful",
            "fantastic", "awesome", "perfect", "love", "like",
            "happy", "joy", "pleased", "satisfied", "best",
            "better", "nice", "positive", "success", "win",
            "brilliant", "outstanding", "superb", "terrific", "delightful",
            "enjoy", "enjoyable", "fabulous", "marvelous", "pleasant"
    );

    private static final Set<String> NEGATIVE_WORDS = Set.of(
            "bad", "poor", "terrible", "horrible", "awful",
            "hate", "dislike", "disappointed", "sad", "angry",
            "mad", "upset", "problem", "error", "failure",
            "difficult", "hard", "tough", "negative", "worst",
            "worse", "unhappy", "displeased", "annoying", "frustrating",
            "disgusting", "horrific", "dreadful", "miserable", "depressing"
    );

    public static Map<String, String> analyzeSentiment(String text) {
        if (text == null || text.trim().isEmpty()) {
            return Map.of("sentiment", "neutral", "message", "Empty text");
        }

        String normalizedText = text.toLowerCase()
                .replaceAll("[^a-zA-Zа-яА-Я0-9\\s]", " ");

        String[] words = normalizedText.split("\\s+");

        int positiveCount = 0;
        int negativeCount = 0;

        for (String word : words) {
            if (POSITIVE_WORDS.contains(word)) {
                positiveCount++;
            } else if (NEGATIVE_WORDS.contains(word)) {
                negativeCount++;
            }
        }

        String sentiment;
        if (positiveCount > negativeCount) {
            sentiment = "positive";
        } else if (negativeCount > positiveCount) {
            sentiment = "negative";
        } else {
            sentiment = "neutral";
        }

        return Map.of(
                "sentiment", sentiment,
                "positive_words", String.valueOf(positiveCount),
                "negative_words", String.valueOf(negativeCount),
                "text_length", String.valueOf(words.length)
        );
    }
}
