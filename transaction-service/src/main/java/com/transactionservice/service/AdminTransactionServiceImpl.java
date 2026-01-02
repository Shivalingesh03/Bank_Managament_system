package com.transactionservice.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.transactionservice.dto.TransactionResponseDto;
import com.transactionservice.entity.Transaction;
import com.transactionservice.exception.TransactionNotFoundException;
import com.transactionservice.repository.TransactionRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class AdminTransactionServiceImpl implements AdminTransactionService {

    private final TransactionRepository transactionRepository;

    public AdminTransactionServiceImpl(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    /* ---------------- LIST ALL TRANSACTIONS ---------------- */
    @Override
    @Transactional(readOnly = true)
    public List<TransactionResponseDto> getAllTransactions() {
        return transactionRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    /* ---------------- GET TRANSACTION BY ID ---------------- */
    @Override
    @Transactional(readOnly = true)
    public TransactionResponseDto getTransactionById(Integer transactionId) {
        Transaction transaction = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new TransactionNotFoundException(
                        "Transaction not found with id " + transactionId));

        return mapToResponse(transaction);
    }

    /* ---------------- UPDATE TRANSACTION STATUS ---------------- */
    @Override
    public TransactionResponseDto updateTransactionStatus(Integer transactionId, String status) {
        Transaction transaction = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new TransactionNotFoundException(
                        "Transaction not found with id " + transactionId));

        transaction.setTransactionStatus(status.toUpperCase());
        transaction.setUpdatedAt(LocalDateTime.now());

        return mapToResponse(transactionRepository.save(transaction));
    }

    /* ---------------- HELPER ---------------- */
    private TransactionResponseDto mapToResponse(Transaction transaction) {
        return TransactionResponseDto.builder()
                .id(transaction.getId())
                .accountId(transaction.getAccountId())
                .amount(transaction.getAmount())
                .transactionType(transaction.getTransactionType())
                .transactionStatus(transaction.getTransactionStatus())
                .build();
    }
}
