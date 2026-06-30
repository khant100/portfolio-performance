package com.example.performance.repository;

import com.example.performance.entity.PortfolioRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PortfolioRepository extends JpaRepository<PortfolioRecord, Long> {}

