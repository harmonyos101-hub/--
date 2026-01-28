package com.example.mood.controller;

import com.example.mood.dto.RiskAlertResponse;
import com.example.mood.service.RiskService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/risk")
public class RiskController {
    private final RiskService riskService;

    public RiskController(RiskService riskService) {
        this.riskService = riskService;
    }

    @GetMapping
    public RiskAlertResponse check(@RequestParam Long userId) {
        return riskService.checkRisk(userId);
    }
}
