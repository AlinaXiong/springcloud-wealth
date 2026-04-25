package com.wealth.portfolio.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TradeOrderResponse(
        Long orderId,
        Long customerId,
        Long productId,
        String productName,
        BigDecimal amount,
        BigDecimal quantity,
        String status,
        LocalDateTime createdAt
) {
}
