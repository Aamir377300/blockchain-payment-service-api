package com.blockchain.payment.api.service;

import com.blockchain.payment.api.dto.TransactionRequest;
import com.blockchain.payment.api.dto.TransactionResponse;
import com.blockchain.payment.api.entity.Transaction;
import com.blockchain.payment.api.entity.TransactionStatus;
import com.blockchain.payment.api.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class TransactionService {

    private final TransactionRepository transactionRepository;

    @Transactional
    public TransactionResponse createTransaction(String sender, TransactionRequest request) {
        log.info("Creating transaction from {} to {} for {} {}", sender, request.getReceiver(), request.getAmount(), request.getCurrency());
        
        Transaction transaction = Transaction.builder()
                .sender(sender)
                .receiver(request.getReceiver())
                .amount(request.getAmount())
                .currency(request.getCurrency())
                .status(TransactionStatus.COMPLETED) // Mocking completion for now
                .build();

        transaction = transactionRepository.save(transaction);
        return mapToResponse(transaction);
    }

    public List<TransactionResponse> getTransactionsBySender(String sender) {
        return transactionRepository.findBySender(sender).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public TransactionResponse getTransactionById(Long id) {
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
        return mapToResponse(transaction);
    }

    private TransactionResponse mapToResponse(Transaction transaction) {
        return TransactionResponse.builder()
                .id(transaction.getId())
                .sender(transaction.getSender())
                .receiver(transaction.getReceiver())
                .amount(transaction.getAmount())
                .currency(transaction.getCurrency())
                .status(transaction.getStatus())
                .createdAt(transaction.getCreatedAt())
                .blockchainTxId(transaction.getBlockchainTxId())
                .build();
    }
}
