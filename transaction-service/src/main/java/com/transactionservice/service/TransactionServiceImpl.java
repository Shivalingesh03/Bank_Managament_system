package com.transactionservice.service;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.transactionservice.dto.TransactionRequestDto;
import com.transactionservice.dto.TransactionResponseDto;
import com.transactionservice.entity.Transaction;
import com.transactionservice.exception.TransactionNotFoundException;
import com.transactionservice.repository.TransactionRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;

    private static final String SUCCESS = "SUCCESS";

    public TransactionServiceImpl(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    /* ---------------- CUSTOMER: CREATE TRANSACTION ---------------- */
    @Override
    public TransactionResponseDto createTransaction(TransactionRequestDto requestDto) {

        Transaction transaction = Transaction.builder()
                .accountId(requestDto.getAccountId())
                .amount(requestDto.getAmount())
                .transactionType(requestDto.getTransactionType().toUpperCase())
                .transactionStatus(SUCCESS) // Service only records transaction
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        return mapToResponse(transactionRepository.save(transaction));
    }

    /* ---------------- CUSTOMER: GET TRANSACTION BY ID ---------------- */
    @Override
    @Transactional(readOnly = true)
    public TransactionResponseDto getTransactionById(Integer transactionId, Integer customerAccountId) {
        Transaction transaction = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new TransactionNotFoundException(
                        "Transaction not found with id " + transactionId));

        // Ensure customer can see only their own transactions
        if (!transaction.getAccountId().equals(customerAccountId)) {
            throw new IllegalArgumentException("Access denied for this transaction");
        }

        return mapToResponse(transaction);
    }

    /* ---------------- CUSTOMER: LIST TRANSACTIONS ---------------- */
    @Override
    @Transactional(readOnly = true)
    public List<TransactionResponseDto> getTransactionsForCustomer(Integer customerAccountId) {
        return transactionRepository.findByAccountId(customerAccountId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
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

	public void logTransaction(Integer accountId, BigDecimal amount, String type) {

		        Transaction transaction = Transaction.builder()
		                .accountId(accountId)
		                .amount(amount)
		                .transactionType(type)
		                .transactionStatus("SUCCESS")
		                .createdAt(LocalDateTime.now())
		                .updatedAt(LocalDateTime.now())
		                .build();

		        transactionRepository.save(transaction);
		    }
		
	}





	

