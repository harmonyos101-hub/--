package com.example.mood.dto;

public class ChatResponse {
    private String detectedEmotion;
    private String reply;
    private boolean riskAlert;

    public ChatResponse(String detectedEmotion, String reply, boolean riskAlert) {
        this.detectedEmotion = detectedEmotion;
        this.reply = reply;
        this.riskAlert = riskAlert;
    }

    public String getDetectedEmotion() {
        return detectedEmotion;
    }

    public String getReply() {
        return reply;
    }

    public boolean isRiskAlert() {
        return riskAlert;
    }
}
