package com.bank.service;

import com.accountservice.dto.AccountRequestDto;
import com.accountservice.dto.AccountResponseDto;
import com.bank.client.AccountServiceClient;
import com.bank.client.PaymentServiceClient;
import com.bank.dto.CustomerRequestDto;
import com.bank.dto.CustomerResponseDto;
import com.bank.entity.Customer;
import com.bank.exception.CustomerAlreadyExistsException;
import com.bank.exception.CustomerNotFoundException;
import com.bank.repository.CustomerRepository;
import com.bank.service.CustomerService;
import com.bank.client.TransactionServiceClient;

import com.tcs.dto.PaymentRequestDto;
import com.tcs.dto.PaymentResponseDto;
import com.transactionservice.dto.TransactionRequestDto;
import com.transactionservice.dto.TransactionResponseDto;



import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


@Service

public class CustomerServiceImpl implements CustomerService {

	private final CustomerRepository customerRepository;
    private final PaymentServiceClient paymentServiceClient;
    private final AccountServiceClient accountServiceClient;
    private final TransactionServiceClient transactionServiceClient;

    public CustomerServiceImpl(CustomerRepository customerRepository,
            PaymentServiceClient paymentServiceClient,
            AccountServiceClient accountServiceClient,
            TransactionServiceClient transactionServiceClient) {

this.customerRepository = customerRepository;
this.paymentServiceClient = paymentServiceClient;
this.accountServiceClient = accountServiceClient;
this.transactionServiceClient = transactionServiceClient;
}


    /* ---------------- CREATE ---------------- */
    @Override
    public CustomerResponseDto createCustomer(CustomerRequestDto dto) throws CustomerAlreadyExistsException {

        if (customerRepository.existsByEmail(dto.email)) {
            throw new CustomerNotFoundException("Email already exists");
        }

        if (customerRepository.existsByPhoneNumber(dto.phoneNumber)) {
            throw new CustomerAlreadyExistsException("Phone number already exists");
        }

        Customer customer = Customer.builder()
                .firstName(dto.firstName)
                .lastName(dto.lastName)
                .email(dto.email)
                .phoneNumber(dto.phoneNumber)
                .address(dto.address)
                .dateOfBirth(dto.dateOfBirth)
                .identityDocumentNumber(dto.identityDocumentNumber)
                       // SET IN SERVICE
                .build();

        return mapToResponse(customerRepository.save(customer));
    }

    /* ---------------- READ BY ID ---------------- */
    @Override
   
    public CustomerResponseDto getCustomerById(Integer id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new CustomerNotFoundException("Customer not found with id " + id));

        return mapToResponse(customer);
    }

    /* ---------------- PAGINATION ---------------- */
    @Override
    
    public List<CustomerResponseDto> getAllCustomers() {

        int page = 0;        // always first page
        int size = 20;       // FIXED page size (service rule)

        Pageable pageable = PageRequest.of(page, size);

        return customerRepository.findAll(pageable)
                .map(this::mapToResponse)
                .getContent();
    }


    /* ---------------- UPDATE ---------------- */
    @Override
    public CustomerResponseDto updateCustomer(Integer id, CustomerRequestDto dto) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new CustomerNotFoundException("Customer not found with id " + id));

        customer.setFirstName(dto.firstName);
        customer.setLastName(dto.lastName);
        customer.setAddress(dto.address);
        customer.setDateOfBirth(dto.dateOfBirth);

        return mapToResponse(customerRepository.save(customer));
    }

    /* ---------------- DELETE (SOFT) ---------------- */
    @Override
    public void deleteCustomer(Integer id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new CustomerNotFoundException("Customer not found with id " + id));

          // Soft delete
        customerRepository.save(customer);
    }

    /* ---------------- MAPPER ---------------- */
    private CustomerResponseDto mapToResponse(Customer customer) {

        return CustomerResponseDto.builder()
                .customerId(customer.getCustomerId())
                .firstName(customer.getFirstName())
                .lastName(customer.getLastName())
                .email(customer.getEmail())
                .phoneNumber(customer.getPhoneNumber())
                .address(customer.getAddress())
                .dateOfBirth(customer.getDateOfBirth())
                .build();
    }

    /* ---------------- CUSTOMER MAKES PAYMENT ---------------- */
    public PaymentResponseDto makePayment(PaymentRequestDto requestDto) {

        // Validate customer exists
        Customer customer = customerRepository.findById(requestDto.getAccountId())
                .orElseThrow(() ->
                        new CustomerNotFoundException(
                                "Customer not found with Accountid " + requestDto.getAccountId()));

       

        return paymentServiceClient
                .makePayment(requestDto)
                .getBody();
    }
    
    /* ---------------- GET PAYMENTS BY ACCOUNT ---------------- */
    @Override
    public List<PaymentResponseDto> getPaymentsByAccount(Integer accountId) {

        return paymentServiceClient
                .getPaymentsByAccount(accountId)
                .getBody();
    }
   
    
    /* ---------------- CUSTOMER CREATES ACCOUNT ---------------- */
    @Override
    public AccountResponseDto createAccount(AccountRequestDto requestDto) {

        customerRepository.findById(requestDto.getCustomerId())
                .orElseThrow(() ->
                        new CustomerNotFoundException(
                                "Customer not found with id " + requestDto.getCustomerId()));

        // attach customerId to account
        requestDto.setCustomerId(requestDto.getCustomerId());

        return accountServiceClient
                .createAccount(requestDto)
                .getBody();
    }

    /* ---------------- GET ACCOUNT BY ID ---------------- */
    @Override
    public AccountResponseDto getAccountById(Integer customerId,
                                             Integer accountId) {

        customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new CustomerNotFoundException(
                                "Customer not found with id " + customerId));

        return accountServiceClient
                .getAccountById(accountId)
                .getBody();
    }

    /* ---------------- GET ALL ACCOUNTS ---------------- */
    @Override
    public List<AccountResponseDto> getAllAccounts(Integer customerId) {

        customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new CustomerNotFoundException(
                                "Customer not found with id " + customerId));

        return accountServiceClient
                .getAllAccounts()
                .getBody();
    }


    /* ---------------- GET TRANSACTION BY ID ---------------- */
    @Override
    public TransactionResponseDto getTransactionById(
            Integer transactionId,
            Integer customerAccountId) {

        return transactionServiceClient
                .getTransactionById(transactionId, customerAccountId)
                .getBody();
    }

    /* ---------------- GET ALL TRANSACTIONS BY ACCOUNT ---------------- */

    @Override
    public List<TransactionResponseDto> getTransactions(Integer customerAccountId) {

        if (customerAccountId == null) {
            throw new IllegalArgumentException("AccountId is required");
        }

        return transactionServiceClient
                .getTransactions(customerAccountId)
                .getBody();
    }


	

}

   

   
	


