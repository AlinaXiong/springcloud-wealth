package com.wealth.lab;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public class InterviewPlayground {

    public BigDecimal totalAssets(List<BigDecimal> positions) {
        return positions.stream()
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(2, RoundingMode.HALF_UP);
    }

    public RiskLevel evaluateRisk(BigDecimal annualReturnRate, BigDecimal maxDrawdownRate) {
        if (maxDrawdownRate.compareTo(new BigDecimal("0.20")) >= 0) {
            return RiskLevel.HIGH;
        }
        if (annualReturnRate.compareTo(new BigDecimal("0.08")) >= 0) {
            return RiskLevel.MEDIUM;
        }
        return RiskLevel.LOW;
    }
}
