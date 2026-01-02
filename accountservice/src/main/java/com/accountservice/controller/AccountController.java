package com.accountservice.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.accountservice.dto.AccountRequestDto;
import com.accountservice.dto.AccountResponseDto;
import com.accountservice.dto.DebitRequestDto;
import com.accountservice.exception.AccountAlreadyExistsException;
import com.accountservice.service.AccountService;

import jakarta.validation.Valid;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    /* ---------------- CREATE ---------------- */
    @PostMapping
    public ResponseEntity<AccountResponseDto> createAccount( 
    		
            @RequestBody   AccountRequestDto requestDto) throws AccountAlreadyExistsException {

        AccountResponseDto response = accountService.createAccount(requestDto);
        return ResponseEntity.ok(response);
    }

    /* -------- GET ACCOUNT BY ID -------- */
    @GetMapping("/{accountId}")
    public ResponseEntity<?> getAccountById(
            @PathVariable Integer accountId) {

        return ResponseEntity.ok(accountService.getAccountById(accountId));
    }

    /* ---------------- GET ALL (internal pagination) ---------------- */
    @GetMapping
    public ResponseEntity<List<AccountResponseDto>> getAllAccounts() {
        List<AccountResponseDto> accounts = accountService.getAllAccounts();
        return ResponseEntity.ok(accounts);
    }
    
    /* -------- GET ACCOUNT BALANCE -------- */
    @GetMapping("/{accountId}/balance")
    public ResponseEntity<?> getBalance(
            @PathVariable Integer accountId) {

        return ResponseEntity.ok(accountService.getBalance(accountId));
    }

    /* ---------------- UPDATE ---------------- */
    @PutMapping("/{accountId}")
    public ResponseEntity<AccountResponseDto> updateAccount(
            @PathVariable Integer accountId,
            @Valid @RequestBody AccountRequestDto requestDto) {

        AccountResponseDto updated = accountService.updateAccount(accountId, requestDto);
        return ResponseEntity.ok(updated);
    }
    
    

    /* ---------------- CLOSE ACCOUNT ---------------- */
    @DeleteMapping("/{accountId}")
    public ResponseEntity<Void> closeAccount(@PathVariable Integer accountId) {
        accountService.closeAccount(accountId); // sets status = INACTIVE
        return ResponseEntity.noContent().build();
    }
    
    
    @PutMapping("/{accountId}/debit")
    public ResponseEntity<Void> debitAmount(
            @PathVariable Integer accountId,
            @RequestBody DebitRequestDto request) {

        accountService.debit(accountId, request.getAmount());
        return ResponseEntity.ok().build();
    }


    @PutMapping("/{accountId}/credit/{amount}")
    public ResponseEntity<Void> creditAmount(
            @PathVariable Integer accountId,
            @PathVariable BigDecimal amount) {

        accountService.credit(accountId, amount);
        return ResponseEntity.ok().build();
    }


    
}
