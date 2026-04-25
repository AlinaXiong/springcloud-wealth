package com.wealth.customer.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CustomerUpsertRequest(
        @NotBlank String name,
        @NotBlank String riskLevel,
        @NotNull @DecimalMin("0.00") BigDecimal availableBalance,
        @NotBlank @Email String email
) {
}
