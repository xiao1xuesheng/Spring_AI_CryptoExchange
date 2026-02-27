package com.exchange.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDateTime;

public class AIAnalysisResponse {

    private String analysis;
    private String recommendation;
    private String riskLevel;

//    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
//    private LocalDateTime timestamp;

    // JDK8构造函数
    public AIAnalysisResponse() {
//        this.timestamp = LocalDateTime.now();
    }

    public AIAnalysisResponse(String analysis, String recommendation, String riskLevel) {
        this();
        this.analysis = analysis;
        this.recommendation = recommendation;
        this.riskLevel = riskLevel;
    }

    // Getters and Setters
    public String getAnalysis() { return analysis; }
    public void setAnalysis(String analysis) { this.analysis = analysis; }

    public String getRecommendation() { return recommendation; }
    public void setRecommendation(String recommendation) { this.recommendation = recommendation; }

    public String getRiskLevel() { return riskLevel; }
    public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }

//    public LocalDateTime getTimestamp() { return timestamp; }
//    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    @Override
    public String toString() {
        return "AIAnalysisResponse{" +
                "analysis='" + analysis + '\'' +
                ", recommendation='" + recommendation + '\'' +
                ", riskLevel='" + riskLevel + '\'' +
//                ", timestamp=" + timestamp +
                '}';
    }
}
