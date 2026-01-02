package com.bank.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.bank.service.AdminCustomerService;
import com.tcs.dto.TransferResponseDto;

@RestController
@RequestMapping("/api/admin/customers/transfers")
public class AdminCustomerTransferController {

    private final AdminCustomerService adminCustomerService;

    public AdminCustomerTransferController(
            AdminCustomerService adminCustomerService) {
        this.adminCustomerService = adminCustomerService;
    }

    /* -------- GET ALL TRANSFERS -------- */
    @GetMapping
    public ResponseEntity<List<TransferResponseDto>> getAllTransfers() {
        return adminCustomerService.getAllTransfers();
    }

    /* -------- GET TRANSFER BY ID -------- */
    @GetMapping("/{transferId}")
    public ResponseEntity<TransferResponseDto> getTransferById(
            @PathVariable Integer transferId) {

        return adminCustomerService.getTransferById(transferId);
    }
}
