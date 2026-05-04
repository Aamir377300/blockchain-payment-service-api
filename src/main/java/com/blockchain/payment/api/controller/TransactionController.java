package com.blockchain.payment.api.controller;

import com.blockchain.payment.api.dto.TransactionRequest;
import com.blockchain.payment.api.dto.TransactionResponse;
import com.blockchain.payment.api.service.TransactionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
@Tag(name = "Transactions", description = "Endpoints for creating and retrieving transactions")
@SecurityRequirement(name = "Bearer Authentication")
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping
    @Operation(
        summary = "Create a new transaction",
        description = "Initiates a new payment transaction. The sender is automatically identified from the JWT token."
    )
    public ResponseEntity<TransactionResponse> createTransaction(
            @Valid @RequestBody TransactionRequest request,
            Authentication authentication) {
        return ResponseEntity.ok(transactionService.createTransaction(authentication.getName(), request));
    }

    @GetMapping
    @Operation(
        summary = "Get current user's transactions",
        description = "Returns a list of all transactions initiated by the currently authenticated user."
    )
    public ResponseEntity<List<TransactionResponse>> getMyTransactions(Authentication authentication) {
        return ResponseEntity.ok(transactionService.getTransactionsBySender(authentication.getName()));
    }

    @GetMapping("/{id}")
    @Operation(
        summary = "Get transaction by ID",
        description = "Fetches the details of a specific transaction by its unique identifier."
    )
    public ResponseEntity<TransactionResponse> getTransactionById(@PathVariable Long id) {
        return ResponseEntity.ok(transactionService.getTransactionById(id));
    }
}
