package com.example.performance.repository;

import com.example.performance.entity.PortfolioRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PortfolioRepository extends JpaRepository<PortfolioRecord, Long> {
    Optional<PortfolioRecord> findByPortfolioIdAndValuationDate(String portfolioId, String valuationDate);
}
