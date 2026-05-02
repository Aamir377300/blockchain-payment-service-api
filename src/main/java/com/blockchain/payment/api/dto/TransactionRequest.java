package com.blockchain.payment.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class TransactionRequest {
    @NotBlank
    @Schema(example = "0.0.123456", description = "The Hedera Account ID or username of the receiver")
    private String receiver;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = false)
    @Schema(example = "10.5", description = "The amount to transfer")
    private BigDecimal amount;

    @NotBlank
    @Schema(example = "HBAR", description = "The currency code (e.g., HBAR, USD)")
    private String currency;
}
