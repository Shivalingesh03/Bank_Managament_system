package com.bank.controller;


import com.accountservice.dto.AccountRequestDto;
import com.accountservice.dto.AccountResponseDto;
import com.bank.dto.CustomerRequestDto;
import com.bank.dto.CustomerResponseDto;
import com.bank.exception.CustomerAlreadyExistsException;
import com.bank.service.CustomerService;
import com.tcs.dto.PaymentRequestDto;
import com.tcs.dto.PaymentResponseDto;
import com.transactionservice.dto.TransactionResponseDto;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    public ResponseEntity<CustomerResponseDto> createCustomer(
            @Valid @RequestBody CustomerRequestDto requestDto) throws CustomerAlreadyExistsException {

        CustomerResponseDto response = customerService.createCustomer(requestDto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponseDto> getCustomerById(
            @PathVariable Integer id) {

        CustomerResponseDto response = customerService.getCustomerById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<CustomerResponseDto>> getAllCustomers() {

        return ResponseEntity.ok(customerService.getAllCustomers());
    }

    @PutMapping("/{id}")
    public ResponseEntity<CustomerResponseDto> updateCustomer(
            @PathVariable Integer id,
            @Valid @RequestBody CustomerRequestDto requestDto) {

        CustomerResponseDto response =
                customerService.updateCustomer(id, requestDto);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Integer id) {

        customerService.deleteCustomer(id);
        return ResponseEntity.noContent().build();
    }
    
    /* ---------------- CUSTOMER PAYMENT ---------------- */
    @PostMapping("/payments")
    public ResponseEntity<PaymentResponseDto> makePayment(
           
            @Valid @RequestBody PaymentRequestDto requestDto) {

        PaymentResponseDto response =
                customerService.makePayment(requestDto);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    /* ---------------- GET PAYMENTS BY ACCOUNT ---------------- */
    @GetMapping("/payments/account/{accountId}")
    public ResponseEntity<List<PaymentResponseDto>> getPaymentsByAccount(
            @PathVariable Integer accountId) {

        List<PaymentResponseDto> payments =
                customerService.getPaymentsByAccount(accountId);

        return ResponseEntity.ok(payments);
    }
    
    
    
    /* CREATE ACCOUNT */
    @PostMapping("/api/accounts")
    public ResponseEntity<AccountResponseDto> createAccount(
          
            @RequestBody AccountRequestDto requestDto) {
    		
    	AccountResponseDto requestdto = customerService.createAccount(requestDto);
    	
        return new ResponseEntity<>(
        		requestdto,
                HttpStatus.CREATED);
    }

    /* GET ACCOUNT BY ID */
    @GetMapping("/api/accounts/{accountId}")
    public ResponseEntity<AccountResponseDto> getAccountById(
            @PathVariable Integer customerId,
            @PathVariable Integer accountId) {

        return ResponseEntity.ok(
                customerService.getAccountById(customerId, accountId));
    }

    /* GET ALL ACCOUNTS */
    @GetMapping("/api/accounts")
    public ResponseEntity<List<AccountResponseDto>> getAllAccounts(
            @PathVariable Integer customerId) {

        return ResponseEntity.ok(
                customerService.getAllAccounts(customerId));
    }
    

    @GetMapping("/transactions")
    public ResponseEntity<List<TransactionResponseDto>> getTransactions(
            @RequestParam Integer customerAccountId) {

        return ResponseEntity.ok(
                customerService.getTransactions(customerAccountId)
        );
    }
    
    @GetMapping("/transactions/{transactionId}")
    public ResponseEntity<TransactionResponseDto> getTransactionById(
            @PathVariable Integer transactionId,
            @RequestParam Integer customerAccountId) {

        TransactionResponseDto response =
                customerService.getTransactionById(
                        transactionId, customerAccountId);

        return ResponseEntity.ok(response);
    }

  


}
