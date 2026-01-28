package com.example.mood.dto;

public class HeatmapPoint {
    private int hour;
    private long count;

    public HeatmapPoint(int hour, long count) {
        this.hour = hour;
        this.count = count;
    }

    public int getHour() {
        return hour;
    }

    public long getCount() {
        return count;
    }
}
