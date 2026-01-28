package com.example.mood.controller;

import com.example.mood.dto.ChatRequest;
import com.example.mood.dto.ChatResponse;
import com.example.mood.dto.HeatmapPoint;
import com.example.mood.service.ChatService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat")
public class ChatController {
    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public ChatResponse chat(@Valid @RequestBody ChatRequest request) {
        return chatService.chat(request.getUserId(), request.getMessage());
    }

    @GetMapping("/heatmap")
    public List<HeatmapPoint> heatmap(@RequestParam Long userId) {
        return chatService.getStressHeatmap(userId);
    }
}
