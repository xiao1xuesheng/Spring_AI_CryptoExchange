package com.exchange.service;

import com.exchange.dto.AIAnalysisRequest;
import com.exchange.dto.AIAnalysisResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class AIAnalysisClientFallback implements AIAnalysisClient {

    private static final Logger logger = LoggerFactory.getLogger(AIAnalysisClientFallback.class);

    @Override
    public ResponseEntity<AIAnalysisResponse> analyzeMarket(AIAnalysisRequest request) {
        logger.warn("AI分析服务不可用，返回默认分析 - 交易对: {}", request.getSymbol());
        return ResponseEntity.ok(new AIAnalysisResponse(
                String.format("AI服务暂时不可用，基于历史数据显示 %s 价格相对稳定", request.getSymbol()),
                "观望",
                "未知"
        ));
    }

    @Override
    public ResponseEntity<AIAnalysisResponse> quickTest(String symbol) {
        logger.warn("AI测试服务不可用 - 交易对: {}", symbol);

        return ResponseEntity.ok(new AIAnalysisResponse(
                "AI测试服务不可用",
                "观望",
                "未知"
        ));
    }

    @Override
    public String healthCheck() {
        return "AI服务连接失败";
    }
}
