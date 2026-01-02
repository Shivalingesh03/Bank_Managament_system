package com.bank.service;

import java.util.List;

import com.accountservice.dto.AccountRequestDto;
import com.accountservice.dto.AccountResponseDto;
import com.bank.dto.CustomerRequestDto;
import com.bank.dto.CustomerResponseDto;
import com.bank.entity.CustomerStatus;
import com.bank.exception.CustomerAlreadyExistsException;
import com.tcs.dto.PaymentRequestDto;
import com.tcs.dto.PaymentResponseDto;
import com.transactionservice.dto.TransactionResponseDto;

import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;

public interface CustomerService {

	CustomerResponseDto createCustomer(CustomerRequestDto dto) throws CustomerAlreadyExistsException;

	CustomerResponseDto getCustomerById(Integer id);

	

	CustomerResponseDto updateCustomer(Integer id, CustomerRequestDto dto);

	void deleteCustomer(Integer id);

	List<CustomerResponseDto> getAllCustomers();

	PaymentResponseDto makePayment(PaymentRequestDto requestDto);

	AccountResponseDto getAccountById(Integer customerId, Integer accountId);

	List<AccountResponseDto> getAllAccounts(Integer customerId);

	AccountResponseDto createAccount(AccountRequestDto requestDto);

	List<PaymentResponseDto> getPaymentsByAccount(Integer accountId);

	TransactionResponseDto getTransactionById(Integer transactionId, Integer customerAccountId);

	List<TransactionResponseDto> getTransactions(Integer customerAccountId);

	



   


}
