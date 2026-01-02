package com.tcs.client;

import java.math.BigDecimal;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

import com.accountservice.dto.AccountResponseDto;

import jakarta.validation.Valid;


@FeignClient(name = "account-service", url="http://localhost:9002")
public interface AccountClient {
	
	@GetMapping("api/accounts/{accountId}")
    public ResponseEntity<AccountResponseDto> getAccountById(
            @PathVariable Integer accountId);
	
	 @PutMapping("api/accounts/{accountId}/debit")
	    public ResponseEntity<Void> debitAmount(
	            @PathVariable Integer accountId,
	            @Valid @PathVariable BigDecimal amount);

	 @PutMapping("api/accounts/{accountId}/{amount}")
	    public ResponseEntity<Void> creditAmount(
	            @PathVariable Integer accountId,
	            @Valid @PathVariable BigDecimal amount);
}
