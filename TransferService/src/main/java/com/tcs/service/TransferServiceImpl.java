package com.tcs.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.accountservice.dto.AccountResponseDto;
import com.tcs.client.AccountClient;
import com.tcs.client.TransactionClient;
import com.tcs.dto.TransferRequestDto;
import com.tcs.dto.TransferResponseDto;
import com.tcs.entity.Transfer;
import com.tcs.exception.CustomerNotFoundException;
import com.tcs.repository.TransferRepository;

import jakarta.transaction.Transactional;
@Service
@Transactional
public class TransferServiceImpl implements TransferService {

    private final TransferRepository transferRepository;
    private final AccountClient accountClient;
    private final TransactionClient transactionClient;

    public TransferServiceImpl(
            TransferRepository transferRepository,
            AccountClient accountClient,
            TransactionClient transactionClient) {
        this.transferRepository = transferRepository;
        this.accountClient = accountClient;
        this.transactionClient = transactionClient;
    }

    @Override
    public TransferResponseDto initiateTransfer(TransferRequestDto request) throws CustomerNotFoundException {

        if (request.senderAccountId.equals(request.receiverAccountId)) {
            throw new IllegalStateException("Sender and receiver account cannot be same");
        }

        if (request.transferAmount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalStateException("Transfer amount must be greater than zero");
        }

        ResponseEntity<AccountResponseDto> senderResponseEntity = accountClient.getAccountById(request.senderAccountId);
        AccountResponseDto sender = senderResponseEntity.getBody();
        ResponseEntity<AccountResponseDto> receiverResponseEntity = accountClient.getAccountById(request.receiverAccountId);
        AccountResponseDto receiver = receiverResponseEntity.getBody();
        if (sender == null || receiver == null) {
            throw new CustomerNotFoundException("Account not found");
        }

        if (!"ACTIVE".equals(sender.getStatus())) {
            throw new IllegalStateException("Sender account is not active");
        }

        if (sender.getBalance().compareTo(request.transferAmount) < 0) {
            throw new IllegalStateException("Insufficient balance");
        }

        Transfer transfer = Transfer.builder()
                .senderAccountId(request.senderAccountId)
                .receiverAccountId(request.receiverAccountId)
                .transferAmount(request.transferAmount)
                .transferType(request.transferType)
                .transferStatus("INITIATED")
                .transferDate(LocalDate.now())
                .createdAt(LocalDateTime.now())
                .build();

        transferRepository.save(transfer);

        try {
            // Balance update (Account Service)
            accountClient.debitAmount(sender.getAccountId(), request.transferAmount);
            accountClient.creditAmount(receiver.getAccountId(), request.transferAmount);

            // Transaction logging only
            transactionClient.logDebit(sender.getAccountId(), request.transferAmount);
            transactionClient.logCredit(receiver.getAccountId(), request.transferAmount);

            transfer.setTransferStatus("SUCCESS");

        } catch (Exception ex) {
            transfer.setTransferStatus("FAILED");
            throw new IllegalStateException("Transfer failed due to system error");
        }

        return mapToResponse(transfer);
    }

    @Override
    public List<TransferResponseDto> getTransfersBySender(Integer accountId) {
        return transferRepository.findBySenderAccountId(accountId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<TransferResponseDto> getTransfersByReceiver(Integer accountId) {
        return transferRepository.findByReceiverAccountId(accountId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private TransferResponseDto mapToResponse(Transfer transfer) {
        return TransferResponseDto.builder()
                .transferId(transfer.getTransferId())
                .senderAccountId(transfer.getSenderAccountId())
                .receiverAccountId(transfer.getReceiverAccountId())
                .transferAmount(transfer.getTransferAmount())
                .transferType(transfer.getTransferType())
                .transferStatus(transfer.getTransferStatus())
                .transferDate(transfer.getTransferDate())
                .createdAt(transfer.getCreatedAt())
                .build();
    }
}
