package com.example.mood.dto;

import com.example.mood.model.EmotionType;
import java.time.LocalDate;

public class TrendPoint {
    private LocalDate date;
    private EmotionType emotionType;

    public TrendPoint(LocalDate date, EmotionType emotionType) {
        this.date = date;
        this.emotionType = emotionType;
    }

    public LocalDate getDate() {
        return date;
    }

    public EmotionType getEmotionType() {
        return emotionType;
    }
}
