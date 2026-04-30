package com.blockchain.payment.api.repository;

import com.blockchain.payment.api.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findBySender(String sender);
    List<Transaction> findByReceiver(String receiver);
}
