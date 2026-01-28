package com.example.mood.service;

import com.example.mood.dto.RiskAlertResponse;
import com.example.mood.model.EmotionEntry;
import com.example.mood.repository.EmotionEntryRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import org.springframework.stereotype.Service;

@Service
public class RiskService {
    private static final Set<String> RISK_KEYWORDS = Set.of("崩溃", "活不下去", "想死", "自杀", "绝望", "放弃");

    private final EmotionEntryRepository entryRepository;
    private final EmotionEntryService entryService;

    public RiskService(EmotionEntryRepository entryRepository, EmotionEntryService entryService) {
        this.entryRepository = entryRepository;
        this.entryService = entryService;
    }

    public RiskAlertResponse checkRisk(Long userId) {
        boolean consecutiveLowMood = entryService.hasConsecutiveLowMood(userId, 3);
        boolean hasRiskWords = hasRiskKeywords(userId);
        if (consecutiveLowMood || hasRiskWords) {
            String message = "你最近似乎承受了很多情绪压力，是否愿意看看一些专业心理咨询资源？";
            return new RiskAlertResponse(true, message);
        }
        return new RiskAlertResponse(false, "");
    }

    private boolean hasRiskKeywords(Long userId) {
        LocalDate start = LocalDate.now().minusDays(14);
        List<EmotionEntry> entries = entryRepository.findByUserIdAndEntryDateBetween(userId, start, LocalDate.now());
        return entries.stream()
                .map(EmotionEntry::getNote)
                .filter(note -> note != null && !note.isBlank())
                .anyMatch(note -> RISK_KEYWORDS.stream().anyMatch(note::contains));
    }
}
