CREATE TABLE portfolio_record (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    request_id VARCHAR(100),          -- internally generated UUID
    portfolio_id VARCHAR(50) NOT NULL,
    valuation_date VARCHAR(20) NOT NULL,
    portfolio_return_pct DOUBLE,
    benchmark_return_pct DOUBLE,
    excess_return_pct DOUBLE,
    status VARCHAR(20),
    CONSTRAINT uq_portfolio UNIQUE (portfolio_id, valuation_date)
);
