package com.example.performance.Controller;

import com.example.performance.model.PortfolioRequest;
import com.example.performance.model.PortfolioResponse;
import com.example.performance.service.PerformanceService;
import io.github.resilience4j.retry.annotation.Retry;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/performance")
public class PerformanceController {

    private static final Logger log = LoggerFactory.getLogger(PerformanceController.class);
    private final PerformanceService service;

    public PerformanceController(PerformanceService service) {
        this.service = service;
    }

    @PostMapping("/daily-return")
    @CircuitBreaker(name = "performanceService", fallbackMethod = "fallbackResponse")
    @Retry(name = "performanceService")
    public ResponseEntity<PortfolioResponse> calculate(@RequestBody PortfolioRequest req) {
        log.info("Received request portfolioId={} valuationDate={}", req.getPortfolioId(), req.getValuationDate());
        PortfolioResponse res = service.calculate(req);
        log.info("Processed portfolioId={} valuationDate={} status={}", res.getPortfolioId(), res.getValuationDate(), res.getStatus());

        return ResponseEntity.ok(res);
    }

    // Fallback for transient failures
    public ResponseEntity<PortfolioResponse> fallbackResponse(PortfolioRequest req, Throwable t) {
        log.error("Fallback triggered for portfolioId={} valuationDate={} due to {}", req.getPortfolioId(), req.getValuationDate(), t.getMessage());
        PortfolioResponse res = new PortfolioResponse();
        res.setPortfolioId(req.getPortfolioId());
        res.setValuationDate(req.getValuationDate());
        res.setStatus("FAILED");
        res.setReasons(List.of("Service temporarily unavailable"));
        res.setProcessedAt(java.time.Instant.now());
        return ResponseEntity.status(503).body(res);
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Portfolio Performance Service is healthy");
    }
}
