package com.example.mood.controller;

import com.example.mood.dto.EmotionEntryRequest;
import com.example.mood.dto.EmotionEntryResponse;
import com.example.mood.dto.EmotionRatioResponse;
import com.example.mood.dto.StressSourceResponse;
import com.example.mood.dto.TrendPoint;
import com.example.mood.dto.WordCloudItem;
import com.example.mood.service.EmotionEntryService;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/emotions")
public class EmotionEntryController {
    private final EmotionEntryService emotionEntryService;

    public EmotionEntryController(EmotionEntryService emotionEntryService) {
        this.emotionEntryService = emotionEntryService;
    }

    @PostMapping
    public EmotionEntryResponse create(@Valid @RequestBody EmotionEntryRequest request) {
        return emotionEntryService.saveEntry(request);
    }

    @GetMapping
    public List<EmotionEntryResponse> list(@RequestParam Long userId) {
        return emotionEntryService.getEntries(userId);
    }

    @GetMapping("/trend")
    public List<TrendPoint> trend(
            @RequestParam Long userId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        return emotionEntryService.getTrend(userId, start, end);
    }

    @GetMapping("/ratio")
    public EmotionRatioResponse ratio(
            @RequestParam Long userId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        return emotionEntryService.getRatio(userId, start, end);
    }

    @GetMapping("/wordcloud")
    public List<WordCloudItem> wordCloud(
            @RequestParam Long userId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        return emotionEntryService.getWordCloud(userId, start, end);
    }

    @GetMapping("/stress-sources")
    public StressSourceResponse stressSources(
            @RequestParam Long userId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        return emotionEntryService.getStressSources(userId, start, end);
    }
}
