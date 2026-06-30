package com.example.performance.Controller;

import com.example.performance.model.PortfolioRequest;
import com.example.performance.model.PortfolioResponse;
import com.example.performance.service.PerformanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/performance")
public class PerformanceController {

    @Autowired
    private PerformanceService service;

    @PostMapping("/daily-return")
    public ResponseEntity<PortfolioResponse> calculate(@RequestBody PortfolioRequest req) {
        PortfolioResponse res = service.calculate(req);
        return ResponseEntity.ok(res);
    }
}
