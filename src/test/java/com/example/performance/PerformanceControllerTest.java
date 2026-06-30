package com.example.performance;

import com.example.performance.model.PortfolioRequest;
import com.example.performance.model.PortfolioResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class PerformanceControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void testValidScenario() {
        PortfolioRequest req = new PortfolioRequest("PF-1001", "2026-06-14",
                1000000, 1035000, 10000, 1.8, "USD", "advisor01");

        ResponseEntity<PortfolioResponse> response =
                restTemplate.postForEntity("/api/performance/daily-return", req, PortfolioResponse.class);

        assertEquals("VALID", response.getBody().getStatus());
    }

    @Test
    void testInvalidScenario() {
        PortfolioRequest req = new PortfolioRequest("PF-1002", "2026-06-14",
                -1000000, 1035000, 10000, 1.8, "USD", "advisor01");

        ResponseEntity<PortfolioResponse> response =
                restTemplate.postForEntity("/api/performance/daily-return", req, PortfolioResponse.class);

        assertEquals("INVALID_INPUT", response.getBody().getStatus());
    }
}
