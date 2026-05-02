package com.blockchain.payment.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SignupRequest {
    @NotBlank
    @Size(min = 3, max = 20)
    @Schema(example = "new_user", description = "The desired username")
    private String username;

    @NotBlank
    @Size(max = 50)
    @Email
    @Schema(example = "user@example.com", description = "The user's email address")
    private String email;

    @NotBlank
    @Size(min = 6, max = 40)
    @Schema(example = "password123", description = "A secure password (min 6 characters)")
    private String password;
    
    @Schema(example = "USER", description = "The role of the user (USER or ADMIN)")
    private String role; 
}
