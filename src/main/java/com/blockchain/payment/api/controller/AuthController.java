package com.blockchain.payment.api.controller;

import com.blockchain.payment.api.dto.JwtResponse;
import com.blockchain.payment.api.dto.LoginRequest;
import com.blockchain.payment.api.dto.MessageResponse;
import com.blockchain.payment.api.dto.SignupRequest;
import com.blockchain.payment.api.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "Endpoints for user registration and login")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    @Operation(
        summary = "Authenticate user and return JWT token",
        description = "Validates username and password, returning a JWT token for use in subsequent requests."
    )
    public ResponseEntity<JwtResponse> authenticateUser(@Valid @RequestBody LoginRequest loginRequest) {
        return ResponseEntity.ok(authService.authenticateUser(loginRequest));
    }

    @PostMapping("/signup")
    @Operation(
        summary = "Register a new user",
        description = "Creates a new user account. Role defaults to 'USER' if not specified."
    )
    public ResponseEntity<MessageResponse> registerUser(@Valid @RequestBody SignupRequest signUpRequest) {
        authService.registerUser(signUpRequest);
        return ResponseEntity.ok(new MessageResponse("User registered successfully!"));
    }
}
