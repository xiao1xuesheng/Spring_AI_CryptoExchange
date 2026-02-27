package com.exchange.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class AIAnalysisRequest {

    private String symbol;
    private BigDecimal currentPrice;
    private BigDecimal previousPrice;
    private String timeframe = "1h";

    // JDK8构造函数
    public AIAnalysisRequest() {}

    public AIAnalysisRequest(String symbol, BigDecimal currentPrice) {
        this.symbol = symbol;
        this.currentPrice = currentPrice;
    }

    // Getters and Setters
    public String getSymbol() { return symbol; }
    public void setSymbol(String symbol) { this.symbol = symbol; }

    public BigDecimal getCurrentPrice() { return currentPrice; }
    public void setCurrentPrice(BigDecimal currentPrice) { this.currentPrice = currentPrice; }

    public BigDecimal getPreviousPrice() { return previousPrice; }
    public void setPreviousPrice(BigDecimal previousPrice) { this.previousPrice = previousPrice; }

    public String getTimeframe() { return timeframe; }
    public void setTimeframe(String timeframe) { this.timeframe = timeframe; }

    @Override
    public String toString() {
        return "AIAnalysisRequest{" +
                "symbol='" + symbol + '\'' +
                ", currentPrice=" + currentPrice +
                ", previousPrice=" + previousPrice +
                ", timeframe='" + timeframe + '\'' +
                '}';
    }
}
