CREATE TABLE portfolio_record (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  portfolio_id VARCHAR(50),
  valuation_date VARCHAR(20),
  portfolio_return_pct DOUBLE,
  status VARCHAR(20)
);
