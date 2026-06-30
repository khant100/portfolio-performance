package com.example.performance.entity;



import jakarta.persistence.*;
import lombok.Data;



import jakarta.persistence.*;

@Entity
@Data
@Table(name = "portfolio_record")
public class PortfolioRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String requestId;
    private String portfolioId;
    private String valuationDate;
    private double portfolioReturnPct;
    private double benchmarkReturnPct;
    private double excessReturnPct;
    private String status;

    // Getters and Setters
}
