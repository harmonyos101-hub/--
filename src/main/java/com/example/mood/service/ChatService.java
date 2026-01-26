package com.example.mood.service;

import com.example.mood.dto.ChatResponse;
import com.example.mood.dto.HeatmapPoint;
import com.example.mood.model.ChatMessage;
import com.example.mood.repository.ChatMessageRepository;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ChatService {
    private static final Set<String> RISK_KEYWORDS = Set.of("崩溃", "活不下去", "想死", "自杀", "绝望", "放弃");
    private static final Set<String> ANXIOUS_KEYWORDS = Set.of("压力", "焦虑", "紧张", "担心", "考试", "睡不着");
    private static final Set<String> POSITIVE_KEYWORDS = Set.of("开心", "快乐", "轻松", "感恩", "期待");

    private final ChatMessageRepository chatMessageRepository;

    public ChatService(ChatMessageRepository chatMessageRepository) {
        this.chatMessageRepository = chatMessageRepository;
    }

    @Transactional
    public ChatResponse chat(Long userId, String message) {
        String detected = detectEmotion(message);
        boolean riskAlert = containsRisk(message);
        String reply = buildReply(detected, message);

        ChatMessage userMessage = new ChatMessage();
        userMessage.setUserId(userId);
        userMessage.setRole("USER");
        userMessage.setMessage(message);
        userMessage.setEmotionLabel(detected);
        userMessage.setCreatedAt(LocalDateTime.now());
        chatMessageRepository.save(userMessage);

        ChatMessage aiMessage = new ChatMessage();
        aiMessage.setUserId(userId);
        aiMessage.setRole("AI");
        aiMessage.setMessage(reply);
        aiMessage.setEmotionLabel(detected);
        aiMessage.setCreatedAt(LocalDateTime.now());
        chatMessageRepository.save(aiMessage);

        return new ChatResponse(detected, reply, riskAlert);
    }

    public List<HeatmapPoint> getStressHeatmap(Long userId) {
        List<ChatMessage> messages = chatMessageRepository.findByUserIdOrderByCreatedAtAsc(userId);
        Map<Integer, Long> counts = new HashMap<>();
        for (ChatMessage message : messages) {
            if ("USER".equals(message.getRole()) && isStressLabel(message.getEmotionLabel())) {
                int hour = message.getCreatedAt().getHour();
                counts.merge(hour, 1L, Long::sum);
            }
        }
        List<HeatmapPoint> points = new ArrayList<>();
        for (int hour = 0; hour < 24; hour++) {
            points.add(new HeatmapPoint(hour, counts.getOrDefault(hour, 0L)));
        }
        return points;
    }

    private boolean isStressLabel(String label) {
        return "ANXIOUS".equals(label) || "NEGATIVE".equals(label) || "STRESSED".equals(label);
    }

    private boolean containsRisk(String text) {
        return RISK_KEYWORDS.stream().anyMatch(text::contains);
    }

    private String detectEmotion(String text) {
        String normalized = text.toLowerCase(Locale.ROOT);
        if (containsRisk(text)) {
            return "RISK";
        }
        if (ANXIOUS_KEYWORDS.stream().anyMatch(normalized::contains)) {
            return "ANXIOUS";
        }
        if (POSITIVE_KEYWORDS.stream().anyMatch(normalized::contains)) {
            return "POSITIVE";
        }
        return "NEGATIVE";
    }

    private String buildReply(String label, String text) {
        return switch (label) {
            case "RISK" -> "我听到你正在经历非常艰难的时刻。你愿意的话，我们可以先一起做几次深呼吸，或者联系身边信任的人。";
            case "ANXIOUS" -> "听起来你正在承受不小的压力。要不要试着把事情拆成更小的步骤，我们一起慢慢来？";
            case "POSITIVE" -> "很高兴听到你有一些积极的感受！可以多说一点让你开心的事情吗？";
            default -> "谢谢你愿意分享，我能感受到这段时间对你不容易。我们可以一起找找哪一点最需要被照顾。";
        };
    }
}
