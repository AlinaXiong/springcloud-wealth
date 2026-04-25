package com.wealth.common.api;

import java.math.BigDecimal;

public record ProductView(
        Long id,
        String code,
        String name,
        String category,
        String riskLevel,
        BigDecimal nav,
        BigDecimal annualYield,
        Boolean enabled
) {
}
