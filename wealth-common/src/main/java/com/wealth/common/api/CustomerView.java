package com.wealth.common.api;

import java.math.BigDecimal;

public record CustomerView(Long id, String name, String riskLevel, BigDecimal availableBalance, String email) {
}
