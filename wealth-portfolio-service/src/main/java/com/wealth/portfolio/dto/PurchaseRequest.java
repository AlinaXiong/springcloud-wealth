package com.wealth.portfolio.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public record PurchaseRequest(
        @NotNull(message = "客户ID不能为空") Long customerId,
        @NotNull(message = "产品ID不能为空") Long productId,
        @NotNull(message = "申购金额不能为空") @DecimalMin(value = "1000.00", message = "最小申购金额为1000") BigDecimal amount
) {
}
