package com.wealth.customer.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "wm_customer")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String riskLevel;

    @Column(nullable = false, precision = 18, scale = 2)
    private BigDecimal availableBalance;

    @Column(nullable = false)
    private String email;

    public Customer() {
    }

    public Customer(Long id, String name, String riskLevel, BigDecimal availableBalance, String email) {
        this.id = id;
        this.name = name;
        this.riskLevel = riskLevel;
        this.availableBalance = availableBalance;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public BigDecimal getAvailableBalance() {
        return availableBalance;
    }

    public String getEmail() {
        return email;
    }
}
