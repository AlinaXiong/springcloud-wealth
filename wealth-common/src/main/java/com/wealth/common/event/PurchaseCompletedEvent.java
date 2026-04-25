package com.wealth.common.event;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PurchaseCompletedEvent(
        String eventId,
        Long orderId,
        Long customerId,
        Long productId,
        String productName,
        BigDecimal amount,
        BigDecimal quantity,
        LocalDateTime occurredAt
) {
}
