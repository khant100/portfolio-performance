package com.example.performance.model;

import lombok.Data;



import java.time.Instant;
import java.util.List;

public class PortfolioResponse {

    private String portfolioId;
    private String valuationDate;
    private double portfolioReturnPct;
    private double benchmarkReturnPct;
    private double excessReturnPct;
    private String status;
    private List<String> reasons;
    private Instant processedAt;

    public PortfolioResponse() {}

    public PortfolioResponse(String portfolioId, String valuationDate,
                             double portfolioReturnPct, double benchmarkReturnPct,
                             double excessReturnPct, String status,
                             List<String> reasons, Instant processedAt) {
        this.portfolioId = portfolioId;
        this.valuationDate = valuationDate;
        this.portfolioReturnPct = portfolioReturnPct;
        this.benchmarkReturnPct = benchmarkReturnPct;
        this.excessReturnPct = excessReturnPct;
        this.status = status;
        this.reasons = reasons;
        this.processedAt = processedAt;
    }

    // Getters and Setters
    public String getPortfolioId() { return portfolioId; }
    public void setPortfolioId(String portfolioId) { this.portfolioId = portfolioId; }

    public String getValuationDate() { return valuationDate; }
    public void setValuationDate(String valuationDate) { this.valuationDate = valuationDate; }

    public double getPortfolioReturnPct() { return portfolioReturnPct; }
    public void setPortfolioReturnPct(double portfolioReturnPct) { this.portfolioReturnPct = portfolioReturnPct; }

    public double getBenchmarkReturnPct() { return benchmarkReturnPct; }
    public void setBenchmarkReturnPct(double benchmarkReturnPct) { this.benchmarkReturnPct = benchmarkReturnPct; }

    public double getExcessReturnPct() { return excessReturnPct; }
    public void setExcessReturnPct(double excessReturnPct) { this.excessReturnPct = excessReturnPct; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public List<String> getReasons() { return reasons; }
    public void setReasons(List<String> reasons) { this.reasons = reasons; }

    public Instant getProcessedAt() { return processedAt; }
    public void setProcessedAt(Instant processedAt) { this.processedAt = processedAt; }
}

