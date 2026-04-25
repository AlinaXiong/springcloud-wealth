package com.wealth.lab;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class InterviewPlaygroundTest {

    private final InterviewPlayground playground = new InterviewPlayground();

    @Test
    void shouldCalculateTotalAssets() {
        BigDecimal total = playground.totalAssets(List.of(
                new BigDecimal("10000.129"),
                new BigDecimal("2388.876"),
                new BigDecimal("600.00")
        ));

        assertThat(total).isEqualByComparingTo(new BigDecimal("12989.01"));
    }

    @Test
    void shouldEvaluateHighRiskWhenDrawdownIsLarge() {
        RiskLevel riskLevel = playground.evaluateRisk(
                new BigDecimal("0.05"),
                new BigDecimal("0.25")
        );

        assertThat(riskLevel).isEqualTo(RiskLevel.HIGH);
    }

    @Test
    void shouldEvaluateMediumRiskWhenReturnIsGoodAndDrawdownIsControlled() {
        RiskLevel riskLevel = playground.evaluateRisk(
                new BigDecimal("0.10"),
                new BigDecimal("0.08")
        );

        assertThat(riskLevel).isEqualTo(RiskLevel.MEDIUM);
    }
}
