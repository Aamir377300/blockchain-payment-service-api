package com.blockchain.payment.api.grpc;

import com.blockchain.payment.grpc.TransactionRequest;
import com.blockchain.payment.grpc.TransactionResponse;
import com.blockchain.payment.grpc.TransactionVerificationServiceGrpc;
import io.grpc.stub.StreamObserver;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class TransactionGrpcService extends TransactionVerificationServiceGrpc.TransactionVerificationServiceImplBase {

    @Override
    public void verifyTransaction(TransactionRequest request, StreamObserver<TransactionResponse> responseObserver) {
        log.info("gRPC: Verifying transaction {}", request.getTransactionId());
        
        // Mock verification logic
        TransactionResponse response = TransactionResponse.newBuilder()
                .setVerified(true)
                .setStatus("SUCCESS")
                .setDetails("Transaction verified by gRPC service")
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
