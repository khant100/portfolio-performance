package com.example.performance.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class PortfolioRecord {
    @Id
    @GeneratedValue
    private Long id;
    private String portfolioId;
    private String valuationDate;
    private double portfolioReturnPct;
    private String status;
}

