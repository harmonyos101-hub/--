package com.example.mood.dto;

import com.example.mood.model.EmotionType;
import java.util.Map;

public class EmotionRatioResponse {
    private Map<EmotionType, Long> counts;

    public EmotionRatioResponse(Map<EmotionType, Long> counts) {
        this.counts = counts;
    }

    public Map<EmotionType, Long> getCounts() {
        return counts;
    }
}
