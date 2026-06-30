package com.example.performance.model;

public class PortfolioResponse {
    private String portfolioId;
    private String valuationDate;
    private double portfolioReturnPct;
    private double benchmarkReturnPct;
    private double excessReturnPct;
    private String status;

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

    // Helper method for chaining
    public PortfolioResponse withStatus(String status) {
        this.status = status;
        return this;
    }
}
