package com.blockchain.payment.api.service;

import com.hedera.hashgraph.sdk.*;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeoutException;

@Service
@Slf4j
public class HederaService {

    @Value("${hedera.network:testnet}")
    private String network;

    @Value("${hedera.operator.id:}")
    private String operatorId;

    @Value("${hedera.operator.key:}")
    private String operatorKey;

    private Client client;

    @PostConstruct
    public void init() {
        if (operatorId.isEmpty() || operatorKey.isEmpty()) {
            log.warn("Hedera operator credentials not provided. Hedera features will be limited.");
            return;
        }

        try {
            AccountId myAccountId = AccountId.fromString(operatorId);
            PrivateKey myPrivateKey = PrivateKey.fromString(operatorKey);

            if (network.equalsIgnoreCase("mainnet")) {
                client = Client.forMainnet();
            } else {
                client = Client.forTestnet();
            }
            client.setOperator(myAccountId, myPrivateKey);
            log.info("Hedera client initialized for {}", network);
        } catch (Exception e) {
            log.error("Failed to initialize Hedera client: {}", e.getMessage());
        }
    }

    public String createAccount() throws TimeoutException, PrecheckStatusException, ReceiptStatusException {
        if (client == null) throw new RuntimeException("Hedera client not initialized");

        PrivateKey newKey = PrivateKey.generateED25519();
        PublicKey newPublicKey = newKey.getPublicKey();

        TransactionResponse response = new AccountCreateTransaction()
                .setKey(newPublicKey)
                .setInitialBalance(new Hbar(10))
                .execute(client);

        TransactionReceipt receipt = response.getReceipt(client);
        AccountId newAccountId = receipt.accountId;

        log.info("Created Hedera account: {} with private key: {}", newAccountId, newKey);
        return String.format("Account: %s, PrivateKey: %s", newAccountId, newKey);
    }

    public String getBalance(String accountId) throws TimeoutException, PrecheckStatusException {
        if (client == null) throw new RuntimeException("Hedera client not initialized");

        AccountBalance balance = new AccountBalanceQuery()
                .setAccountId(AccountId.fromString(accountId))
                .execute(client);

        return balance.hbars.toString();
    }
}
