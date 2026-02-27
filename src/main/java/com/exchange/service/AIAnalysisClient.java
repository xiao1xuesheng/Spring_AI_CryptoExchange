package com.exchange.service;

import com.exchange.dto.AIAnalysisRequest;
import com.exchange.dto.AIAnalysisResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@FeignClient(
        name = "ai-service",
        url = "${ai.service.url:http://localhost:8081}",
        fallback = AIAnalysisClientFallback.class
)
public interface AIAnalysisClient {

    @PostMapping("/api/v1/ai/analyze")
    ResponseEntity<AIAnalysisResponse> analyzeMarket(@RequestBody AIAnalysisRequest request);

    @GetMapping("/api/v1/ai/test/{symbol}")
    ResponseEntity<AIAnalysisResponse> quickTest(@PathVariable("symbol") String symbol);

    @GetMapping("/api/v1/ai/health")
    String healthCheck();
}