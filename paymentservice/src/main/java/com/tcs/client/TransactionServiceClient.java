package com.tcs.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.HttpEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.tcs.dto.PaymentResponseDto;
import com.transactionservice.dto.TransactionRequestDto;
import com.transactionservice.dto.TransactionResponseDto;

import jakarta.validation.Valid;

@FeignClient(name="transaction-service", url="http://localhost:9006")
public interface TransactionServiceClient {
	
	
	 @PostMapping("/api/customer/transactions")
	    public ResponseEntity<TransactionResponseDto> createTransaction(
	            @Valid @RequestBody TransactionRequestDto requestDto);

	public HttpEntity<PaymentResponseDto> getTransactionById(Integer transactionId, Integer customerAccountId);

	public HttpEntity<PaymentResponseDto> getTransactions(Integer customerAccountId);
}
