package com.bank.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.accountservice.dto.AccountRequestDto;
import com.accountservice.dto.AccountResponseDto;
import com.bank.client.AdminAccountFeignClient;
import com.bank.client.AdminPaymentFeignClient;
import com.bank.client.AdminTransactionFeignClient;
import com.bank.client.AdminTransferFeignClient;
import com.bank.dto.CustomerRequestDto;
import com.bank.dto.CustomerResponseDto;
import com.bank.entity.Customer;
import com.bank.exception.CustomerNotFoundException;
import com.bank.repository.CustomerRepository;
import com.tcs.dto.PaymentResponseDto;
import com.tcs.dto.TransferResponseDto;
import com.transactionservice.dto.TransactionResponseDto;

@Service
@Transactional
public class AdminCustomerServiceImpl implements AdminCustomerService {

    private final CustomerRepository customerRepository;
    private final AdminAccountFeignClient accountFeignClient;
    private final AdminPaymentFeignClient paymentFeignClient;
    private final AdminTransactionFeignClient transactionFeignClient;
    private final AdminTransferFeignClient transferFeignClient;

    public AdminCustomerServiceImpl(
            CustomerRepository customerRepository,
            AdminAccountFeignClient accountFeignClient,
            AdminPaymentFeignClient paymentFeignClient,
            AdminTransactionFeignClient transactionFeignClient,
            AdminTransferFeignClient transferFeignClient) {

        this.customerRepository = customerRepository;
        this.accountFeignClient = accountFeignClient;
        this.paymentFeignClient = paymentFeignClient;
        this.transactionFeignClient = transactionFeignClient;
        this.transferFeignClient = transferFeignClient;
    }

    /* ---------------- GET ALL CUSTOMERS ---------------- */
    @Override
    @Transactional(readOnly = true)
    public List<CustomerResponseDto> getAllCustomers() {
        return customerRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    /* ---------------- GET CUSTOMER BY ID ---------------- */
    @Override
    @Transactional(readOnly = true)
    public CustomerResponseDto getCustomerById(Integer customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new CustomerNotFoundException(
                                "Customer not found with id " + customerId));
        return mapToResponse(customer);
    }

    /* ---------------- UPDATE CUSTOMER ---------------- */
    @Override
    public CustomerResponseDto updateCustomer(
            Integer customerId,
            CustomerRequestDto requestDto) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new CustomerNotFoundException(
                                "Customer not found with id " + customerId));

        customer.setFirstName(requestDto.getFirstName());
        customer.setEmail(requestDto.getEmail());
        customer.setPhoneNumber(requestDto.getPhoneNumber());

        return mapToResponse(customerRepository.save(customer));
    }

    /* ---------------- DEACTIVATE CUSTOMER ---------------- */
    @Override
    public void deactivateCustomer(Integer customerId) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new CustomerNotFoundException(
                                "Customer not found with id " + customerId));

        if ("INACTIVE".equals(customer.getStatus())) {
            throw new IllegalStateException("Customer already inactive");
        }

        customer.setStatus("INACTIVE");
        customerRepository.save(customer);
    }

    /* ---------------- MAPPER ---------------- */
    private CustomerResponseDto mapToResponse(Customer customer) {
        return CustomerResponseDto.builder()
                .customerId(customer.getCustomerId())
                .firstName(customer.getFirstName())
                .email(customer.getEmail())
                .phoneNumber(customer.getPhoneNumber())
                .status(customer.getStatus())
                .createdAt(customer.getCreatedAt())
                .build();
    }

    /* ---------------- ACCOUNTS ---------------- */
    @Override
    public ResponseEntity<List<AccountResponseDto>> getAllAccounts() {
        return accountFeignClient.getAllAccounts();
    }

    @Override
    public ResponseEntity<AccountResponseDto> getAccountById(Integer accountId) {
        return accountFeignClient.getAccountById(accountId);
    }

    @Override
    public ResponseEntity<AccountResponseDto> updateAccount(
            Integer accountId, AccountRequestDto requestDto) {
        return accountFeignClient.updateAccount(accountId, requestDto);
    }

    @Override
    public ResponseEntity<Void> softDeleteAccount(Integer accountId) {
        return accountFeignClient.softDeleteAccount(accountId);
    }

    /* ---------------- PAYMENTS ---------------- */
    @Override
    public List<PaymentResponseDto> getAllPayments() {
        return paymentFeignClient.getAllPayments();
    }

    @Override
    public PaymentResponseDto getPaymentById(Integer paymentId) {
        return paymentFeignClient.getPaymentById(paymentId);
    }

    /* ---------------- TRANSACTIONS ---------------- */
    @Override
    public ResponseEntity<List<TransactionResponseDto>> getAllTransactions() {
        return transactionFeignClient.getAllTransactions();
    }

    @Override
    public ResponseEntity<TransactionResponseDto> getTransactionById(
            Integer transactionId) {
        return transactionFeignClient.getTransactionById(transactionId);
    }

    @Override
    public ResponseEntity<TransactionResponseDto> updateTransactionStatus(
            Integer transactionId, String status) {
        return transactionFeignClient
                .updateTransactionStatus(transactionId, status);
    }

    /* ---------------- TRANSFERS ---------------- */
    @Override
    public ResponseEntity<List<TransferResponseDto>> getAllTransfers() {
        return transferFeignClient.getAllTransfers();
    }

    @Override
    public ResponseEntity<TransferResponseDto> getTransferById(
            Integer transferId) {
        return transferFeignClient.getTransferById(transferId);
    }
}
