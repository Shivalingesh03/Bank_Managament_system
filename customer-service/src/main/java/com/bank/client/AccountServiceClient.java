package com.bank.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.accountservice.dto.AccountRequestDto;
import com.accountservice.dto.AccountResponseDto;

import jakarta.validation.Valid;

@FeignClient(name="account-client", url="http://localhost:9002")
public interface AccountServiceClient {
	
	@PostMapping("/api/accounts")
    public ResponseEntity<AccountResponseDto> createAccount(
            @RequestBody AccountRequestDto requestDto);
	
	@GetMapping("/api/accounts{accountId}")
    public ResponseEntity<AccountResponseDto> getAccountById(
            @PathVariable Integer accountId); 
	
	   @GetMapping("/api/accounts")
	    public ResponseEntity<List<AccountResponseDto>> getAllAccounts();
   
}
