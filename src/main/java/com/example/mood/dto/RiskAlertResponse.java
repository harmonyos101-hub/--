package com.example.mood.dto;

public class RiskAlertResponse {
    private boolean shouldAlert;
    private String message;

    public RiskAlertResponse(boolean shouldAlert, String message) {
        this.shouldAlert = shouldAlert;
        this.message = message;
    }

    public boolean isShouldAlert() {
        return shouldAlert;
    }

    public String getMessage() {
        return message;
    }
}
