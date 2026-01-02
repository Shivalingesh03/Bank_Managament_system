package com.transactionservice.service;

import java.util.List;

import com.transactionservice.dto.TransactionResponseDto;

public interface AdminTransactionService {

	List<TransactionResponseDto> getAllTransactions();

	TransactionResponseDto getTransactionById(Integer transactionId);

	TransactionResponseDto updateTransactionStatus(Integer transactionId, String status);

}
