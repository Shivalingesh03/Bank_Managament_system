package com.bank.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.transactionservice.dto.TransactionRequestDto;
import com.transactionservice.dto.TransactionResponseDto;

import jakarta.validation.Valid;


@FeignClient(name="transaction-client", url="http://localhost:9006")
public interface TransactionServiceClient {
	
	
	 
	 @GetMapping("/api/customer/transactions/{transactionId}")
	    public ResponseEntity<TransactionResponseDto> getTransactionById(
	            @PathVariable Integer transactionId,
	            @RequestParam Integer customerAccountId);
	 
	 
	 @GetMapping("/api/customer/transactions")
	    public ResponseEntity<List<TransactionResponseDto>> getTransactions(
	            @RequestParam Integer customerAccountId);
	
}
	    