package com.example.performance.model;

public class PortfolioRequest {
    private String portfolioId;
    private String valuationDate;
    private double beginMarketValue;
    private double endMarketValue;
    private double netCashFlow;
    private double benchmarkReturnPct;
    private String currency;
    private String requestedBy;

    // Constructors
    public PortfolioRequest() {}
    public PortfolioRequest(String portfolioId, String valuationDate,
                            double beginMarketValue, double endMarketValue,
                            double netCashFlow, double benchmarkReturnPct,
                            String currency, String requestedBy) {
        this.portfolioId = portfolioId;
        this.valuationDate = valuationDate;
        this.beginMarketValue = beginMarketValue;
        this.endMarketValue = endMarketValue;
        this.netCashFlow = netCashFlow;
        this.benchmarkReturnPct = benchmarkReturnPct;
        this.currency = currency;
        this.requestedBy = requestedBy;
    }

    // Getters and Setters
    public String getPortfolioId() { return portfolioId; }
    public void setPortfolioId(String portfolioId) { this.portfolioId = portfolioId; }

    public String getValuationDate() { return valuationDate; }
    public void setValuationDate(String valuationDate) { this.valuationDate = valuationDate; }

    public double getBeginMarketValue() { return beginMarketValue; }
    public void setBeginMarketValue(double beginMarketValue) { this.beginMarketValue = beginMarketValue; }

    public double getEndMarketValue() { return endMarketValue; }
    public void setEndMarketValue(double endMarketValue) { this.endMarketValue = endMarketValue; }

    public double getNetCashFlow() { return netCashFlow; }
    public void setNetCashFlow(double netCashFlow) { this.netCashFlow = netCashFlow; }

    public double getBenchmarkReturnPct() { return benchmarkReturnPct; }
    public void setBenchmarkReturnPct(double benchmarkReturnPct) { this.benchmarkReturnPct = benchmarkReturnPct; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public String getRequestedBy() { return requestedBy; }
    public void setRequestedBy(String requestedBy) { this.requestedBy = requestedBy; }
}
