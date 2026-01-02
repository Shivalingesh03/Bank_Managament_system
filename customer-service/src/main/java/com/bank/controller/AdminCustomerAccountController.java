package com.bank.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.accountservice.dto.AccountRequestDto;
import com.accountservice.dto.AccountResponseDto;
import com.bank.service.AdminCustomerService;

@RestController
@RequestMapping("/api/admin/customers/accounts")
public class AdminCustomerAccountController {

    private final AdminCustomerService adminCustomerService;

    public AdminCustomerAccountController(AdminCustomerService adminCustomerService) {
        this.adminCustomerService = adminCustomerService;
    }

    /* -------- GET ALL ACCOUNTS (ADMIN) -------- */
    @GetMapping
    public ResponseEntity<List<AccountResponseDto>> getAllAccounts() {
        return adminCustomerService.getAllAccounts();
    }

    /* -------- GET ACCOUNT BY ID -------- */
    @GetMapping("/{accountId}")
    public ResponseEntity<AccountResponseDto> getAccountById(
            @PathVariable Integer accountId) {

        return adminCustomerService.getAccountById(accountId);
    }

    /* -------- UPDATE ACCOUNT -------- */
    @PutMapping("/{accountId}")
    public ResponseEntity<AccountResponseDto> updateAccount(
            @PathVariable Integer accountId,
            @RequestBody AccountRequestDto requestDto) {

        return adminCustomerService.updateAccount(accountId, requestDto);
    }

    /* -------- SOFT DELETE ACCOUNT -------- */
    @DeleteMapping("/{accountId}")
    public ResponseEntity<Void> softDeleteAccount(
            @PathVariable Integer accountId) {

        return adminCustomerService.softDeleteAccount(accountId);
    }
}
