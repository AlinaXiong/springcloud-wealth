package com.wealth.portfolio.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record HoldingResponse(
        Long productId,
        String productName,
        BigDecimal quantity,
        BigDecimal investedAmount,
        BigDecimal currentValue,
        LocalDateTime lastUpdated
) {
}
