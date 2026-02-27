package com.exchange.service;

import com.exchange.dto.AIAnalysisRequest;
import com.exchange.dto.AIAnalysisResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.concurrent.CompletableFuture;

@Service
public class TradeService {

    private static final Logger logger = LoggerFactory.getLogger(TradeService.class);

    @Autowired
    private AIAnalysisClient aiAnalysisClient;

    /**
     * 交易执行 - 集成AI分析
     */
    public String executeTrade(String symbol, BigDecimal price, String side) {
        logger.info("📈 执行交易 - 交易对: {}, 价格: {}, 方向: {}", symbol, price, side);

        try {
            // 1. 先获取AI市场分析
            AIAnalysisResponse aiAnalysis = getMarketAnalysis(symbol, price);
            logger.info("🤖 AI分析结果: {}", aiAnalysis.getRecommendation());

            // 2. 基于AI建议和用户操作做风险提示
            String riskWarning = generateRiskWarning(aiAnalysis, side);

            // 3. 执行实际交易逻辑
            String tradeResult = processActualTrade(symbol, price, side);

            // 4. 返回包含AI分析的交易结果
            return formatTradeResult(tradeResult, aiAnalysis, riskWarning);

        } catch (Exception e) {
            logger.error("❌ 交易执行失败: ", e);
            return "交易失败: " + e.getMessage();
        }
    }

    /**
     * 异步获取市场分析
     */
    public CompletableFuture<AIAnalysisResponse> getMarketAnalysisAsync(String symbol, BigDecimal currentPrice) {
        return CompletableFuture.supplyAsync(() -> {
            return getMarketAnalysis(symbol, currentPrice);
        });
    }

    /**
     * 同步获取市场分析
     */
    public AIAnalysisResponse getMarketAnalysis(String symbol, BigDecimal currentPrice) {
        logger.info("🔍 请求AI市场分析 - {}: ${}", symbol, currentPrice);

        AIAnalysisRequest request = new AIAnalysisRequest(symbol, currentPrice);
        // 可以设置更多参数
        request.setTimeframe("1h");

        ResponseEntity<AIAnalysisResponse> response = aiAnalysisClient.analyzeMarket(request);
        logger.debug("📊 AI分析响应: {}", response);

        return response.getBody();
    }

    private String generateRiskWarning(AIAnalysisResponse aiAnalysis, String side) {
        String aiRecommendation = aiAnalysis.getRecommendation().toLowerCase();
        String riskLevel = aiAnalysis.getRiskLevel();

        StringBuilder warning = new StringBuilder();

        // 检查AI建议与用户操作是否一致
        if ("buy".equals(side.toLowerCase()) || "买入".equals(side)) {
            if (aiRecommendation.contains("卖出") || aiRecommendation.contains("sell")) {
                warning.append("⚠️ 风险提示: AI建议卖出，但您选择买入，请谨慎操作！");
            } else if (aiRecommendation.contains("买入") || aiRecommendation.contains("buy")) {
                warning.append("✅ AI建议与您的操作一致");
            }
        } else if ("sell".equals(side.toLowerCase()) || "卖出".equals(side)) {
            if (aiRecommendation.contains("买入") || aiRecommendation.contains("buy")) {
                warning.append("⚠️ 风险提示: AI建议买入，但您选择卖出，请谨慎操作！");
            } else if (aiRecommendation.contains("卖出") || aiRecommendation.contains("sell")) {
                warning.append("✅ AI建议与您的操作一致");
            }
        }

        // 添加风险等级提示
        if ("高".equals(riskLevel)) {
            warning.append(" 🔴 当前风险等级较高！");
        } else if ("中".equals(riskLevel)) {
            warning.append(" 🟡 当前风险等级适中");
        } else if ("低".equals(riskLevel)) {
            warning.append(" 🟢 当前风险等级较低");
        }

        return warning.toString();
    }

    private String processActualTrade(String symbol, BigDecimal price, String side) {
        // 模拟实际交易逻辑
        logger.info("💰 处理实际交易逻辑...");

        // 这里是你现有的交易系统逻辑
        // 比如: 检查余额、风控、订单匹配等

        return String.format("交易成功 - %s %s at $%s", side, symbol, price);
    }

    private String formatTradeResult(String tradeResult, AIAnalysisResponse aiAnalysis, String riskWarning) {
        StringBuilder result = new StringBuilder();
        result.append("🎯 交易执行结果:\n");
        result.append("• 交易状态: ").append(tradeResult).append("\n");
        result.append("• AI分析: ").append(aiAnalysis.getAnalysis()).append("\n");
        result.append("• AI建议: ").append(aiAnalysis.getRecommendation()).append("\n");
        result.append("• 风险提示: ").append(riskWarning);

        return result.toString();
    }
}
