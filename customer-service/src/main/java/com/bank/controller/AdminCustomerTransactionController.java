package com.bank.controller;



import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.bank.service.AdminCustomerService;
import com.transactionservice.dto.TransactionResponseDto;

@RestController
@RequestMapping("/api/admin/customers/transactions")
public class AdminCustomerTransactionController {

    private final AdminCustomerService adminCustomerService;

    public AdminCustomerTransactionController(
            AdminCustomerService adminCustomerService) {
        this.adminCustomerService = adminCustomerService;
    }

    /* -------- GET ALL TRANSACTIONS -------- */
    @GetMapping
    public ResponseEntity<List<TransactionResponseDto>> getAllTransactions() {
        return adminCustomerService.getAllTransactions();
    }

    /* -------- GET TRANSACTION BY ID -------- */
    @GetMapping("/{transactionId}")
    public ResponseEntity<TransactionResponseDto> getTransactionById(
            @PathVariable Integer transactionId) {

        return adminCustomerService.getTransactionById(transactionId);
    }

    /* -------- UPDATE TRANSACTION STATUS -------- */
    @PutMapping("/{transactionId}/status")
    public ResponseEntity<TransactionResponseDto> updateTransactionStatus(
            @PathVariable Integer transactionId,
            @RequestParam String status) {

        return adminCustomerService
                .updateTransactionStatus(transactionId, status);
    }
}
