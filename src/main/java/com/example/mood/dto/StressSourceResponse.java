package com.example.mood.dto;

import java.util.Map;

public class StressSourceResponse {
    private Map<String, Long> sources;

    public StressSourceResponse(Map<String, Long> sources) {
        this.sources = sources;
    }

    public Map<String, Long> getSources() {
        return sources;
    }
}
