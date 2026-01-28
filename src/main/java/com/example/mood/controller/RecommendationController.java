package com.example.mood.controller;

import com.example.mood.dto.RecommendationResponse;
import com.example.mood.model.EmotionType;
import com.example.mood.service.RecommendationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/recommendations")
public class RecommendationController {
    private final RecommendationService recommendationService;

    public RecommendationController(RecommendationService recommendationService) {
        this.recommendationService = recommendationService;
    }

    @GetMapping
    public RecommendationResponse recommend(@RequestParam EmotionType emotionType) {
        return new RecommendationResponse(recommendationService.recommendForEmotion(emotionType));
    }
}
