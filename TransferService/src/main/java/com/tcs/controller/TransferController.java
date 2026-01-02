package com.tcs.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.dto.TransferRequestDto;
import com.tcs.dto.TransferResponseDto;
import com.tcs.exception.CustomerNotFoundException;
import com.tcs.service.TransferService;

@RestController
@RequestMapping("/api/transfers")
public class TransferController {

    private final TransferService transferService;

    public TransferController(TransferService transferService) {
        this.transferService = transferService;
    }

    // Initiate a transfer
    @PostMapping
    public ResponseEntity<TransferResponseDto> initiateTransfer(
            @RequestBody TransferRequestDto request) throws CustomerNotFoundException {

        return ResponseEntity.ok(transferService.initiateTransfer(request));
    }

    // View transfers sent by customer
    @GetMapping("/sent/{accountId}")
    public ResponseEntity<List<TransferResponseDto>> getSentTransfers(
            @PathVariable Integer accountId) {

        return ResponseEntity.ok(
                transferService.getTransfersBySender(accountId));
    }

    // View transfers received by customer
    @GetMapping("/received/{accountId}")
    public ResponseEntity<List<TransferResponseDto>> getReceivedTransfers(
            @PathVariable Integer accountId) {

        return ResponseEntity.ok(
                transferService.getTransfersByReceiver(accountId));
    }
}
