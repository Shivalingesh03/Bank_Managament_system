package com.transactionservice.controller;



import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.transactionservice.dto.TransactionRequestDto;
import com.transactionservice.dto.TransactionResponseDto;
import com.transactionservice.service.TransactionService;

import jakarta.validation.Valid;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/customer/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    /* ---------------- CREATE TRANSACTION ---------------- */
    @PostMapping
    public ResponseEntity<TransactionResponseDto> createTransaction(
            @Valid @RequestBody TransactionRequestDto requestDto) {

        return ResponseEntity.ok(transactionService.createTransaction(requestDto));
    }

    /* ---------------- GET TRANSACTION BY ID ---------------- */
    @GetMapping("/{transactionId}")
    public ResponseEntity<TransactionResponseDto> getTransactionById(
            @PathVariable Integer transactionId,
            @RequestParam Integer customerAccountId) { // pass logged-in account id

        return ResponseEntity.ok(
                transactionService.getTransactionById(transactionId, customerAccountId));
    }

    /* ---------------- LIST ALL CUSTOMER TRANSACTIONS ---------------- */
    @GetMapping
    public ResponseEntity<List<TransactionResponseDto>> getTransactions(
            @RequestParam Integer customerAccountId) {

        return ResponseEntity.ok(transactionService.getTransactionsForCustomer(customerAccountId));
    }
    

    /* -------- LOG DEBIT -------- */
    @PostMapping("/debit")
    public ResponseEntity<Void> logDebit(
            @RequestParam Integer accountId,
            @RequestParam BigDecimal amount) {

        transactionService.logTransaction(accountId, amount, "DEBIT");
        return ResponseEntity.ok().build();
    }

    /* -------- LOG CREDIT -------- */
    @PostMapping("/credit")
    public ResponseEntity<Void> logCredit(
            @RequestParam Integer accountId,
            @RequestParam BigDecimal amount) {

        transactionService.logTransaction(accountId, amount, "CREDIT");
        return ResponseEntity.ok().build();
    }
}
