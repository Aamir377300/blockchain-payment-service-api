package com.blockchain.payment.api.controller;

import com.blockchain.payment.api.service.HederaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/hedera")
@RequiredArgsConstructor
@Tag(name = "Hedera Integration", description = "Endpoints for Hedera network operations")
@SecurityRequirement(name = "Bearer Authentication")
public class HederaController {

    private final HederaService hederaService;

    @PostMapping("/create-account")
    @Operation(summary = "Create a new Hedera testnet account")
    public ResponseEntity<String> createAccount() {
        try {
            return ResponseEntity.ok(hederaService.createAccount());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    @GetMapping("/balance/{accountId}")
    @Operation(summary = "Check Hedera account balance")
    public ResponseEntity<String> getBalance(@PathVariable String accountId) {
        try {
            return ResponseEntity.ok(hederaService.getBalance(accountId));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }
}
