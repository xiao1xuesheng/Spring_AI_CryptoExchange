package com.exchange.controller;

import com.exchange.dto.AIAnalysisResponse;
import com.exchange.service.TradeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.concurrent.CompletableFuture;

@Slf4j
@RestController
@RequestMapping("/api/v1/trade")
public class TradeController {

    @Autowired
    private TradeService tradeService;

    /**
     * 执行交易 - 集成AI分析
     */
    @PostMapping("/execute")
    public ResponseEntity<String> executeTrade(
            @RequestParam String symbol,
            @RequestParam BigDecimal price,
            @RequestParam String side) {

        log.info("📥 收到交易请求: {} {} at ${}", side, symbol, price);

        String result = tradeService.executeTrade(symbol, price, side);
        return ResponseEntity.ok(result);
    }

    /**
     * 获取AI市场分析
     */
    @GetMapping("/analysis/{symbol}")
    public ResponseEntity<AIAnalysisResponse> getAnalysis(
            @PathVariable String symbol,
            @RequestParam BigDecimal price) {

        AIAnalysisResponse analysis = tradeService.getMarketAnalysis(symbol, price);
        return ResponseEntity.ok(analysis);
    }

    /**
     * 异步获取AI分析
     */
    @GetMapping("/analysis-async/{symbol}")
    public CompletableFuture<ResponseEntity<AIAnalysisResponse>> getAnalysisAsync(
            @PathVariable String symbol,
            @RequestParam BigDecimal price) {

        return tradeService.getMarketAnalysisAsync(symbol, price)
                .thenApply(ResponseEntity::ok);
    }

    /**
     * 健康检查
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        System.out.println("🔍 System.out 测试: " + new java.util.Date());
        log.error("❌ ERROR级别测试");
        log.warn("⚠️ WARN级别测试");
        log.info("ℹ️ INFO级别测试");
        return ResponseEntity.ok("交易所系统运行正常 - JDK8");
    }
}
