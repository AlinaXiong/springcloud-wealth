package com.wealth.product.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProductUpsertRequest(
        @NotBlank String code,
        @NotBlank String name,
        @NotBlank String category,
        @NotBlank String riskLevel,
        @NotNull @DecimalMin("0.0001") BigDecimal nav,
        @NotNull BigDecimal annualYield,
        @NotNull Boolean enabled
) {
}
