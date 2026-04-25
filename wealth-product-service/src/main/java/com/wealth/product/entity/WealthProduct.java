package com.wealth.product.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "wm_product")
public class WealthProduct {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String code;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String category;

    @Column(nullable = false)
    private String riskLevel;

    @Column(nullable = false, precision = 18, scale = 4)
    private BigDecimal nav;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal annualYield;

    @Column(nullable = false)
    private Boolean enabled;

    public WealthProduct() {
    }

    public WealthProduct(Long id, String code, String name, String category, String riskLevel, BigDecimal nav, BigDecimal annualYield, Boolean enabled) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.category = category;
        this.riskLevel = riskLevel;
        this.nav = nav;
        this.annualYield = annualYield;
        this.enabled = enabled;
    }

    public Long getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public BigDecimal getNav() {
        return nav;
    }

    public BigDecimal getAnnualYield() {
        return annualYield;
    }

    public Boolean getEnabled() {
        return enabled;
    }
}
