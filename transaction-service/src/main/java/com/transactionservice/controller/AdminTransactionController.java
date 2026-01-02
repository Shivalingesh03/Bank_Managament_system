package com.transactionservice.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.transactionservice.dto.TransactionResponseDto;
import com.transactionservice.service.AdminTransactionService;

import java.util.List;

@RestController
@RequestMapping("/api/admin/transactions")
public class AdminTransactionController {

    private final AdminTransactionService transactionService;

    public AdminTransactionController(AdminTransactionService transactionService) {
        this.transactionService = transactionService;
    }

    /* ---------------- LIST ALL TRANSACTIONS ---------------- */
    @GetMapping
    public ResponseEntity<List<TransactionResponseDto>> getAllTransactions() {
        return ResponseEntity.ok(transactionService.getAllTransactions());
    }

    /* ---------------- GET TRANSACTION BY ID ---------------- */
    @GetMapping("/{transactionId}")
    public ResponseEntity<TransactionResponseDto> getTransactionById(
            @PathVariable Integer transactionId) {

        return ResponseEntity.ok(transactionService.getTransactionById(transactionId));
    }

    /* ---------------- UPDATE TRANSACTION STATUS ---------------- */
    @PutMapping("/{transactionId}/status")
    public ResponseEntity<TransactionResponseDto> updateTransactionStatus(
            @PathVariable Integer transactionId,
            @RequestParam String status) {

        return ResponseEntity.ok(transactionService.updateTransactionStatus(transactionId, status));
    }
}
