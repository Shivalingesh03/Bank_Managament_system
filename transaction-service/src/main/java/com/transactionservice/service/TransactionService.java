package com.transactionservice.service;



import java.math.BigDecimal;
import java.util.List;

import com.transactionservice.dto.TransactionRequestDto;
import com.transactionservice.dto.TransactionResponseDto;

public interface TransactionService {

    // Customer operations
    TransactionResponseDto createTransaction(TransactionRequestDto requestDto);

    TransactionResponseDto getTransactionById(Integer transactionId, Integer customerId);

    List<TransactionResponseDto> getTransactionsForCustomer(Integer customerId);

	void logTransaction(Integer accountId, BigDecimal amount, String type);

  
}

