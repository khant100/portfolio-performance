package com.example.performance.service;

import com.example.performance.model.PortfolioRequest;
import com.example.performance.model.PortfolioResponse;
import org.springframework.stereotype.Service;

@Service
public class PerformanceService {

    public PortfolioResponse calculate(PortfolioRequest req) {
        PortfolioResponse res = new PortfolioResponse();
        res.setPortfolioId(req.getPortfolioId());
        res.setValuationDate(req.getValuationDate());
        res.setBenchmarkReturnPct(req.getBenchmarkReturnPct());

        // Validation
        if (req.getBeginMarketValue() <= 0 || req.getEndMarketValue() <= 0)
            return res.withStatus("INVALID_INPUT");
        if (req.getCurrency() == null || req.getCurrency().isBlank())
            return res.withStatus("INVALID_INPUT");

        double portfolioReturn = ((req.getEndMarketValue() - req.getBeginMarketValue() - req.getNetCashFlow())
                / req.getBeginMarketValue()) * 100;
        res.setPortfolioReturnPct(portfolioReturn);
        res.setExcessReturnPct(portfolioReturn - req.getBenchmarkReturnPct());

        double diff = Math.abs(portfolioReturn - req.getBenchmarkReturnPct());
        double cashFlowRatio = Math.abs(req.getNetCashFlow()) / req.getBeginMarketValue();

        if (diff > 5 || cashFlowRatio > 0.2)
            return res.withStatus("REVIEW_REQUIRED");

        return res.withStatus("VALID");
    }
}
