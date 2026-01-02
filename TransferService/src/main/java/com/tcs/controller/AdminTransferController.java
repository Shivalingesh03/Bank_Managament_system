package com.tcs.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.dto.TransferResponseDto;
import com.tcs.exception.CustomerNotFoundException;
import com.tcs.service.AdminTransferService;

@RestController
@RequestMapping("/admin/transfers")
public class AdminTransferController {

    private final AdminTransferService adminTransferService;

    public AdminTransferController(AdminTransferService adminTransferService) {
        this.adminTransferService = adminTransferService;
    }

    // View all transfers
    @GetMapping
    public ResponseEntity<List<TransferResponseDto>> getAllTransfers() {
        return ResponseEntity.ok(
                adminTransferService.getAllTransfers());
    }

    // View transfer by ID
    @GetMapping("/{transferId}")
    public ResponseEntity<TransferResponseDto> getTransferById(
            @PathVariable Integer transferId) throws CustomerNotFoundException {

        return ResponseEntity.ok(
                adminTransferService.getTransferById(transferId));
    }
}
