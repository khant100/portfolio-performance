package com.example.performance.service;

import com.example.performance.entity.PortfolioRecord;
import com.example.performance.model.PortfolioRequest;
import com.example.performance.model.PortfolioResponse;
import com.example.performance.repository.PortfolioRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
public class PerformanceService {

    private final PortfolioRepository repo;

    public PerformanceService(PortfolioRepository repo) {
        this.repo = repo;
    }

    public PortfolioResponse calculate(PortfolioRequest req) {
        // Idempotency check
        Optional<PortfolioRecord> existing = repo.findByPortfolioIdAndValuationDate(req.getPortfolioId(), req.getValuationDate());
        if (existing.isPresent()) {
            return mapToResponse(existing.get(), "DUPLICATE_REQUEST");
        }

        // Validation
        if (req.getBeginMarketValue() <= 0 || req.getEndMarketValue() <= 0)
            return invalidResponse(req, "INVALID_INPUT", "Market values must be positive");
        if (req.getCurrency() == null || req.getCurrency().isBlank())
            return invalidResponse(req, "INVALID_INPUT", "Currency missing");

        double portfolioReturn = ((req.getEndMarketValue() - req.getBeginMarketValue() - req.getNetCashFlow())
                / req.getBeginMarketValue()) * 100;
        double excessReturn = portfolioReturn - req.getBenchmarkReturnPct();

        String status;
        double diff = Math.abs(portfolioReturn - req.getBenchmarkReturnPct());
        double cashFlowRatio = Math.abs(req.getNetCashFlow()) / req.getBeginMarketValue();

        if (diff > 5 || cashFlowRatio > 0.2)
            status = "REVIEW_REQUIRED";
        else
            status = "VALID";

        PortfolioRecord record = new PortfolioRecord();
        record.setPortfolioId(req.getPortfolioId());
        record.setValuationDate(req.getValuationDate());
        record.setPortfolioReturnPct(portfolioReturn);
        record.setBenchmarkReturnPct(req.getBenchmarkReturnPct());
        record.setExcessReturnPct(excessReturn);
        record.setStatus(status);
        repo.save(record);

        return mapToResponse(record, null);
    }

    private PortfolioResponse mapToResponse(PortfolioRecord record, String warning) {
        PortfolioResponse res = new PortfolioResponse();
        res.setPortfolioId(record.getPortfolioId());
        res.setValuationDate(record.getValuationDate());
        res.setPortfolioReturnPct(record.getPortfolioReturnPct());
        res.setBenchmarkReturnPct(record.getBenchmarkReturnPct());
        res.setExcessReturnPct(record.getExcessReturnPct());
        res.setStatus(record.getStatus());
        res.setProcessedAt(Instant.now());
        res.setReasons(warning == null ? java.util.Collections.emptyList() : List.of(warning));
        return res;
    }

    private PortfolioResponse invalidResponse(PortfolioRequest req, String status, String warning) {
        PortfolioResponse res = new PortfolioResponse();
        res.setPortfolioId(req.getPortfolioId());
        res.setValuationDate(req.getValuationDate());
        res.setStatus(status);
        res.setReasons(warning == null ? java.util.Collections.emptyList() : List.of(warning));
        res.setProcessedAt(Instant.now());
        return res;
    }
}
