package com.accountservice.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.accountservice.dto.AccountRequestDto;
import com.accountservice.dto.AccountResponseDto;
import com.accountservice.service.AdminAccountService;

@RestController
@RequestMapping("/api/admin/accounts")
public class AdminAccountController {

    private final AdminAccountService adminAccountService;

    public AdminAccountController(AdminAccountService adminAccountService) {
        this.adminAccountService = adminAccountService;
    }

    /* ---------------- GET ALL ACCOUNTS ---------------- */
    @GetMapping
    public ResponseEntity<List<AccountResponseDto>> getAllAccounts() {
        return ResponseEntity.ok(adminAccountService.getAllAccounts());
    }

    /* ---------------- GET ACCOUNT BY ID ---------------- */
    @GetMapping("/{accountId}")
    public ResponseEntity<AccountResponseDto> getAccountById(@PathVariable Integer accountId) {
        return ResponseEntity.ok(adminAccountService.getAccountById(accountId));
    }

    /* ---------------- UPDATE ACCOUNT ---------------- */
    @PutMapping("/{accountId}")
    public ResponseEntity<AccountResponseDto> updateAccount(
            @PathVariable Integer accountId,
            @RequestBody AccountRequestDto requestDto) {

        return ResponseEntity.ok(adminAccountService.updateAccount(accountId, requestDto));
    }

    /* ---------------- SOFT DELETE (ADMIN) ---------------- */
    @DeleteMapping("/{accountId}")
    public ResponseEntity<Void> softDeleteAccount(@PathVariable Integer accountId) {
        adminAccountService.softDeleteAccount(accountId);
        return ResponseEntity.noContent().build();
    }
}
