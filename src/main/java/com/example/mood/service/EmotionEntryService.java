package com.example.mood.service;

import com.example.mood.dto.EmotionEntryRequest;
import com.example.mood.dto.EmotionEntryResponse;
import com.example.mood.dto.EmotionRatioResponse;
import com.example.mood.dto.StressSourceResponse;
import com.example.mood.dto.TrendPoint;
import com.example.mood.dto.WordCloudItem;
import com.example.mood.model.EmotionEntry;
import com.example.mood.model.EmotionTag;
import com.example.mood.model.EmotionType;
import com.example.mood.repository.EmotionEntryRepository;
import com.example.mood.repository.EmotionTagRepository;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmotionEntryService {
    private final EmotionEntryRepository entryRepository;
    private final EmotionTagRepository tagRepository;

    public EmotionEntryService(EmotionEntryRepository entryRepository, EmotionTagRepository tagRepository) {
        this.entryRepository = entryRepository;
        this.tagRepository = tagRepository;
    }

    @Transactional
    public EmotionEntryResponse saveEntry(EmotionEntryRequest request) {
        EmotionEntry entry = new EmotionEntry();
        entry.setUserId(request.getUserId());
        entry.setEmotionType(request.getEmotionType());
        entry.setNote(request.getNote());
        entry.setEntryDate(request.getEntryDate() == null ? LocalDate.now() : request.getEntryDate());

        if (request.getTags() != null) {
            Set<EmotionTag> tags = request.getTags().stream()
                    .filter(tag -> tag != null && !tag.isBlank())
                    .map(String::trim)
                    .map(this::findOrCreateTag)
                    .collect(Collectors.toSet());
            entry.setTags(tags);
        }

        EmotionEntry saved = entryRepository.save(entry);
        return toResponse(saved);
    }

    public List<TrendPoint> getTrend(Long userId, LocalDate start, LocalDate end) {
        LocalDate safeStart = start == null ? LocalDate.now().minusDays(7) : start;
        LocalDate safeEnd = end == null ? LocalDate.now() : end;
        return entryRepository.findByUserIdAndEntryDateBetween(userId, safeStart, safeEnd).stream()
                .sorted(Comparator.comparing(EmotionEntry::getEntryDate))
                .map(entry -> new TrendPoint(entry.getEntryDate(), entry.getEmotionType()))
                .toList();
    }

    public EmotionRatioResponse getRatio(Long userId, LocalDate start, LocalDate end) {
        LocalDate safeStart = start == null ? LocalDate.now().minusDays(7) : start;
        LocalDate safeEnd = end == null ? LocalDate.now() : end;
        Map<EmotionType, Long> counts = entryRepository.findByUserIdAndEntryDateBetween(userId, safeStart, safeEnd).stream()
                .collect(Collectors.groupingBy(EmotionEntry::getEmotionType, Collectors.counting()));
        return new EmotionRatioResponse(counts);
    }

    public List<WordCloudItem> getWordCloud(Long userId, LocalDate start, LocalDate end) {
        LocalDate safeStart = start == null ? LocalDate.now().minusDays(7) : start;
        LocalDate safeEnd = end == null ? LocalDate.now() : end;
        Map<String, Long> counts = new HashMap<>();
        entryRepository.findByUserIdAndEntryDateBetween(userId, safeStart, safeEnd).forEach(entry -> {
            if (entry.getNote() != null) {
                List<String> tokens = tokenize(entry.getNote());
                tokens.forEach(token -> counts.merge(token, 1L, Long::sum));
            }
            entry.getTags().forEach(tag -> counts.merge(tag.getName(), 1L, Long::sum));
        });
        return counts.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(30)
                .map(entry -> new WordCloudItem(entry.getKey(), entry.getValue()))
                .toList();
    }

    public StressSourceResponse getStressSources(Long userId, LocalDate start, LocalDate end) {
        LocalDate safeStart = start == null ? LocalDate.now().minusDays(30) : start;
        LocalDate safeEnd = end == null ? LocalDate.now() : end;
        Map<String, Long> counts = entryRepository.findByUserIdAndEntryDateBetween(userId, safeStart, safeEnd).stream()
                .flatMap(entry -> entry.getTags().stream())
                .map(EmotionTag::getName)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        return new StressSourceResponse(counts);
    }

    public List<EmotionEntryResponse> getEntries(Long userId) {
        return entryRepository.findByUserId(userId).stream()
                .sorted(Comparator.comparing(EmotionEntry::getEntryDate).reversed())
                .map(this::toResponse)
                .toList();
    }

    public boolean hasConsecutiveLowMood(Long userId, int days) {
        LocalDate today = LocalDate.now();
        List<EmotionEntry> entries = entryRepository.findByUserIdAndEntryDateBetween(userId, today.minusDays(days - 1), today);
        Map<LocalDate, EmotionEntry> byDate = entries.stream()
                .collect(Collectors.toMap(EmotionEntry::getEntryDate, Function.identity(), (a, b) -> a));
        for (int i = 0; i < days; i++) {
            EmotionEntry entry = byDate.get(today.minusDays(i));
            if (entry == null) {
                return false;
            }
            if (!(entry.getEmotionType() == EmotionType.SAD
                    || entry.getEmotionType() == EmotionType.ANXIOUS
                    || entry.getEmotionType() == EmotionType.STRESSED)) {
                return false;
            }
        }
        return true;
    }

    private EmotionTag findOrCreateTag(String name) {
        return tagRepository.findByName(name)
                .orElseGet(() -> tagRepository.save(new EmotionTag(name)));
    }

    private EmotionEntryResponse toResponse(EmotionEntry entry) {
        EmotionEntryResponse response = new EmotionEntryResponse();
        response.setId(entry.getId());
        response.setUserId(entry.getUserId());
        response.setEmotionType(entry.getEmotionType());
        response.setNote(entry.getNote());
        response.setEntryDate(entry.getEntryDate());
        response.setTags(entry.getTags().stream().map(EmotionTag::getName).sorted().toList());
        return response;
    }

    private List<String> tokenize(String text) {
        String normalized = text.toLowerCase(Locale.ROOT);
        String[] tokens = normalized.split("[^\\p{IsAlphabetic}\\p{IsDigit}\\p{IsHan}]+");
        List<String> words = new ArrayList<>();
        for (String token : tokens) {
            if (token.length() > 1) {
                words.add(token);
            }
        }
        return words;
    }
}
