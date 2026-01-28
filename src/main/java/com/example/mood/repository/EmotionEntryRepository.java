package com.example.mood.repository;

import com.example.mood.model.EmotionEntry;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmotionEntryRepository extends JpaRepository<EmotionEntry, Long> {
    List<EmotionEntry> findByUserIdAndEntryDateBetween(Long userId, LocalDate start, LocalDate end);

    List<EmotionEntry> findByUserId(Long userId);
}
