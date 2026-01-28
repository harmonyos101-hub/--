package com.example.mood.dto;

public class WordCloudItem {
    private String word;
    private Long count;

    public WordCloudItem(String word, Long count) {
        this.word = word;
        this.count = count;
    }

    public String getWord() {
        return word;
    }

    public Long getCount() {
        return count;
    }
}
