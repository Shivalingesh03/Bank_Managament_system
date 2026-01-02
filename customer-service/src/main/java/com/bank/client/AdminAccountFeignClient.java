package com.bank.client;



import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.accountservice.dto.AccountRequestDto;
import com.accountservice.dto.AccountResponseDto;

@FeignClient(name = "account-service",url="http://localhost:9002")
public interface AdminAccountFeignClient {

    @GetMapping("/api/admin/accounts")
    ResponseEntity<List<AccountResponseDto>> getAllAccounts();

    @GetMapping("/api/admin/accounts/{accountId}")
    ResponseEntity<AccountResponseDto> getAccountById(
            @PathVariable Integer accountId);

    @PutMapping("/api/admin/accounts/{accountId}")
    ResponseEntity<AccountResponseDto> updateAccount(
            @PathVariable Integer accountId,
            @RequestBody AccountRequestDto requestDto);

    @DeleteMapping("/api/admin/accounts/{accountId}")
    ResponseEntity<Void> softDeleteAccount(
            @PathVariable Integer accountId);
}
