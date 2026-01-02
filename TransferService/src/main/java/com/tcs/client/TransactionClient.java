package com.tcs.client;

import java.math.BigDecimal;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.transactionservice.dto.TransactionRequestDto;
import com.transactionservice.dto.TransactionResponseDto;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@FeignClient(name = "transaction-service", url="http://localhost:9006")
public interface TransactionClient {

    @PostMapping("/api/customer/transactions")
    ResponseEntity<TransactionResponseDto> createTransaction(
            @RequestBody TransactionRequestDto requestDto);
    
    @PostMapping("/api/customer/debit")
    public ResponseEntity<Void> logDebit(
            @RequestParam Integer accountId,
            @RequestParam BigDecimal amount);
    
    @PostMapping("/api/customer/credit")
    public ResponseEntity<Void> logCredit(
            @RequestParam Integer accountId,
            @RequestParam BigDecimal amount);
}
