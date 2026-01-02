package com.tcs.client;

import java.math.BigDecimal;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.accountservice.dto.AccountRequestDto;
import com.accountservice.dto.AccountResponseDto;
import com.accountservice.dto.DebitRequestDto;

import jakarta.validation.Valid;

@FeignClient(name="transaction-client", url="http://localhost:9002")
public interface AccountClient {

    @GetMapping("/api/accounts/{accountId}")
    ResponseEntity<AccountResponseDto> getAccountById(@PathVariable Integer accountId);

    @PutMapping("/api/accounts/{accountId}/debit")
    ResponseEntity<Void> debitAmount(
            @PathVariable Integer accountId,
            @RequestBody DebitRequestDto debitRequestDto);
    
    @PutMapping("/{accountId}/credit/{amount}")
    public ResponseEntity<Void> creditAmount(
            @PathVariable Integer accountId,
            @PathVariable BigDecimal amount);
    
}
