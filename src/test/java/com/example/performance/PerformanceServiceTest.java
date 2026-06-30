package com.example.performance;

import com.example.performance.model.PortfolioRequest;
import com.example.performance.model.PortfolioResponse;
import com.example.performance.service.PerformanceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class PerformanceServiceTest {

    @Autowired
    private PerformanceService service;

    @Test
    void testValidScenario() {
        PortfolioRequest req = new PortfolioRequest("PF-1001", "2026-06-14", 1000000, 1035000, 10000, 1.8, "USD", "advisor01");
        PortfolioResponse res = service.calculate(req);
        assertEquals("VALID", res.getStatus());
    }

    @Test
    void testInvalidInput() {
        PortfolioRequest req = new PortfolioRequest("PF-1002", "2026-06-14", -1000000, 1035000, 10000, 1.8, "USD", "advisor01");
        PortfolioResponse res = service.calculate(req);
        assertEquals("INVALID_INPUT", res.getStatus());
    }

    @Test
    void testReviewRequired() {
        PortfolioRequest req = new PortfolioRequest("PF-1003", "2026-06-14", 1000000, 1100000, 250000, 1.8, "USD", "advisor01");
        PortfolioResponse res = service.calculate(req);
        assertEquals("REVIEW_REQUIRED", res.getStatus());
    }
}
