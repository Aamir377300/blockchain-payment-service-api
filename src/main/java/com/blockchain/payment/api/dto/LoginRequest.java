package com.blockchain.payment.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequest {
    @NotBlank
    @Schema(example = "admin", description = "The unique username of the user")
    private String username;

    @NotBlank
    @Schema(example = "admin123", description = "The user's password")
    private String password;
}
