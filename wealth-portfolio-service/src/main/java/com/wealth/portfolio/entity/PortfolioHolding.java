package com.wealth.portfolio.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "wm_portfolio_holding")
public class PortfolioHolding {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long customerId;

    @Column(nullable = false)
    private Long productId;

    @Column(nullable = false)
    private String productName;

    @Column(nullable = false, precision = 18, scale = 4)
    private BigDecimal quantity;

    @Column(nullable = false, precision = 18, scale = 2)
    private BigDecimal investedAmount;

    @Column(nullable = false, precision = 18, scale = 2)
    private BigDecimal currentValue;

    @Column(nullable = false)
    private LocalDateTime lastUpdated;

    public PortfolioHolding() {
    }

    public PortfolioHolding(Long id, Long customerId, Long productId, String productName, BigDecimal quantity,
                            BigDecimal investedAmount, BigDecimal currentValue, LocalDateTime lastUpdated) {
        this.id = id;
        this.customerId = customerId;
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.investedAmount = investedAmount;
        this.currentValue = currentValue;
        this.lastUpdated = lastUpdated;
    }

    public Long getId() {
        return id;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public Long getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public BigDecimal getInvestedAmount() {
        return investedAmount;
    }

    public BigDecimal getCurrentValue() {
        return currentValue;
    }

    public LocalDateTime getLastUpdated() {
        return lastUpdated;
    }

    public void increase(BigDecimal addQuantity, BigDecimal addAmount, BigDecimal newCurrentValue) {
        this.quantity = this.quantity.add(addQuantity);
        this.investedAmount = this.investedAmount.add(addAmount);
        this.currentValue = newCurrentValue;
        this.lastUpdated = LocalDateTime.now();
    }
}
