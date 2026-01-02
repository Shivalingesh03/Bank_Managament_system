package com.bank.client;



import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.transactionservice.dto.TransactionResponseDto;

@FeignClient(name = "transaction-service",url="http://localhost:9006")
public interface AdminTransactionFeignClient {

    @GetMapping("/api/admin/transactions")
    ResponseEntity<List<TransactionResponseDto>> getAllTransactions();

    @GetMapping("/api/admin/transactions/{transactionId}")
    ResponseEntity<TransactionResponseDto> getTransactionById(
            @PathVariable Integer transactionId);

    @PutMapping("/api/admin/transactions/{transactionId}/status")
    ResponseEntity<TransactionResponseDto> updateTransactionStatus(
            @PathVariable Integer transactionId,
            @RequestParam String status);
}
