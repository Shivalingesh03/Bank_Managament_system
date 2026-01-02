package com.bank.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.accountservice.dto.AccountRequestDto;
import com.accountservice.dto.AccountResponseDto;
import com.bank.dto.CustomerRequestDto;
import com.bank.dto.CustomerResponseDto;
import com.tcs.dto.PaymentResponseDto;
import com.tcs.dto.TransferResponseDto;
import com.transactionservice.dto.TransactionResponseDto;



public interface AdminCustomerService {

	List<CustomerResponseDto> getAllCustomers();

	CustomerResponseDto getCustomerById(Integer customerId);

	void deactivateCustomer(Integer customerId);

	CustomerResponseDto updateCustomer(Integer customerId, CustomerRequestDto requestDto);

	ResponseEntity<List<AccountResponseDto>> getAllAccounts();

	ResponseEntity<AccountResponseDto> getAccountById(Integer accountId);

	ResponseEntity<Void> softDeleteAccount(Integer accountId);

	ResponseEntity<AccountResponseDto> updateAccount(Integer accountId, AccountRequestDto requestDto);

	List<PaymentResponseDto> getAllPayments();

	PaymentResponseDto getPaymentById(Integer paymentId) throws Exception;

	ResponseEntity<TransactionResponseDto> getTransactionById(Integer transactionId);

	ResponseEntity<TransactionResponseDto> updateTransactionStatus(Integer transactionId, String status);

	ResponseEntity<List<TransactionResponseDto>> getAllTransactions();

	ResponseEntity<List<TransferResponseDto>> getAllTransfers();

	ResponseEntity<TransferResponseDto> getTransferById(Integer transferId);

    
}
