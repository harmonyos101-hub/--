package com.example.mood.repository;

import com.example.mood.model.EmotionTag;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmotionTagRepository extends JpaRepository<EmotionTag, Long> {
    Optional<EmotionTag> findByName(String name);
}
