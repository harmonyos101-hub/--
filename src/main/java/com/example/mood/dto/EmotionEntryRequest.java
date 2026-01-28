package com.example.mood.dto;

import com.example.mood.model.EmotionType;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.List;

public class EmotionEntryRequest {
    @NotNull
    private Long userId;

    @NotNull
    private EmotionType emotionType;

    private String note;

    private LocalDate entryDate;

    private List<String> tags;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public EmotionType getEmotionType() {
        return emotionType;
    }

    public void setEmotionType(EmotionType emotionType) {
        this.emotionType = emotionType;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public LocalDate getEntryDate() {
        return entryDate;
    }

    public void setEntryDate(LocalDate entryDate) {
        this.entryDate = entryDate;
    }

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags;
    }
}
