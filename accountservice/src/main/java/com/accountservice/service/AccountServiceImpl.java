package com.accountservice.service;


import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.accountservice.dto.AccountRequestDto;
import com.accountservice.dto.AccountResponseDto;
import com.accountservice.entity.Account;
import com.accountservice.exception.AccountAlreadyExistsException;
import com.accountservice.exception.AccountNotFoundException;
import com.accountservice.repository.AccountRepository;

import jakarta.validation.Valid;

import java.math.BigDecimal;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

@Service
@Transactional
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private static final int PAGE_SIZE = 20;

    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    /* ---------------- CREATE ---------------- */
    public AccountResponseDto createAccount(AccountRequestDto requestDto) throws AccountAlreadyExistsException {

        // Set default account type if null or empty
        String accountType = requestDto.getAccountType() == null || requestDto.getAccountType().isBlank()
                ? "SAVINGS" : requestDto.getAccountType().toUpperCase();

        // Check if customer already has this account type
        if (accountRepository.existsByCustomerIdAndAccountType(requestDto.getCustomerId(), accountType)) {
            throw new AccountAlreadyExistsException(
                    "Customer already has an account of type " + accountType);
        }

        Long accountNumber = generateUniqueAccountNumber();
        BigDecimal accountLimit = calculateAccountLimit(accountType);
        BigDecimal minimumBalance = calculateMinimumBalance(accountType);

        Account account = Account.builder()
                .customerId(requestDto.getCustomerId())
                .accountType(accountType)
                .balance(BigDecimal.ZERO)
                .status("ACTIVE")
                .accountNumber(accountNumber)
                .accountLimit(accountLimit)
                .minimumBalance(minimumBalance)
                .build();

        return mapToResponse(accountRepository.save(account));
    }

    public BigDecimal getBalance(int accountId) {
    	 Account account = accountRepository.findById(accountId)
                 .orElseThrow(() -> new AccountNotFoundException(
                         "Account not found with id " + accountId));
		return account.getBalance();
	}
    
   

    /* ---------------- READ ---------------- */
    @Transactional(readOnly = true)
    public AccountResponseDto getAccountById(Integer accountId) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException(
                        "Account not found with id " + accountId));

        return mapToResponse(account);
    }

    /* ---------------- GET ALL WITH INTERNAL PAGINATION ---------------- */
    @Transactional(readOnly = true)
    public List<AccountResponseDto> getAllAccounts() {

        Pageable pageable = PageRequest.of(0, PAGE_SIZE);

        return accountRepository.findAll(pageable)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    /* ---------------- UPDATE ---------------- */
    public AccountResponseDto updateAccount(Integer accountId, AccountRequestDto requestDto) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException(
                        "Account not found with id " + accountId));

        account.setAccountType(requestDto.getAccountType());
        // Do not update accountNumber, balance, or accountLimit here
        return mapToResponse(accountRepository.save(account));
    }

//    /* ---------------- SOFT DELETE ---------------- */
//    public void deleteAccount(Integer accountId) {
//        Account account = accountRepository.findById(accountId)
//                .orElseThrow(() -> new AccountNotFoundException(
//                        "Account not found with id " + accountId));
//
//        account.setStatus("INACTIVE");
//        accountRepository.save(account);
//    }
 
    /* ---------------- Close Account  ---------------- */
    @Override
    public void closeAccount(Integer accountId) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException(
                        "Account not found with id " + accountId));

        if ("INACTIVE".equals(account.getStatus())) {
            throw new IllegalStateException("Account is already inactive");
        }

        account.setStatus("INACTIVE");
        accountRepository.save(account);
    }

    /* ---------------- MAPPERS ---------------- */
    private AccountResponseDto mapToResponse(Account account) {
        return AccountResponseDto.builder()
                .accountId(account.getAccountId())
                .customerId(account.getCustomerId())
                .accountType(account.getAccountType())
                .accountNumber(account.getAccountNumber())
                .balance(account.getBalance())
                .status(account.getStatus())
                .accountLimit(account.getAccountLimit())
                .build();
    }

    /* ---------------- BUSINESS LOGIC HELPERS ---------------- */
    private Long generateUniqueAccountNumber() {
        long number;
        do {
            number = ThreadLocalRandom.current().nextLong(1000000000L, 999999999999L);
        } while (accountRepository.existsByAccountNumber(number));
        return number;
    }

    private BigDecimal calculateAccountLimit(String accountType) {
        // Example: set limit based on account type
        return switch (accountType.toUpperCase()) {
            case "SAVINGS" -> BigDecimal.valueOf(50000);
            case "CURRENT" -> BigDecimal.valueOf(200000);
            default -> BigDecimal.valueOf(100000);
        };
    }
    
    /* Helper for minimum balance */
    private BigDecimal calculateMinimumBalance(String accountType) {
        return switch (accountType) {
            case "SAVINGS" -> BigDecimal.valueOf(1000);
            case "CURRENT" -> BigDecimal.valueOf(10000);
            default -> BigDecimal.valueOf(5000);
        };
    }

    @Override
    public void debit(Integer accountId, BigDecimal amount) {

        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException(
                        "Account not found with id " + accountId));

        if (!"ACTIVE".equals(account.getStatus())) {
            throw new IllegalStateException("Account is not active");
        }

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Invalid debit amount");
        }

        BigDecimal remaining =
                account.getBalance().subtract(amount);

        if (remaining.compareTo(account.getMinimumBalance()) < 0) {
            throw new IllegalStateException("Minimum balance violation");
        }

        account.setBalance(remaining);
        accountRepository.save(account);
    }


	@Override
	public void credit(Integer accountId, @Valid BigDecimal amount) {
		 Account account = accountRepository.findById(accountId)
	                .orElseThrow(() -> new AccountNotFoundException(
	                        "Account not found with id " + accountId));

	        if (!"ACTIVE".equals(account.getStatus())) {
	            throw new IllegalStateException("Account is not active");
	        }

	        if (account.getBalance().compareTo(amount) < 0) {
	            throw new IllegalStateException("Insufficient balance");
	        }

	        account.setBalance(account.getBalance().add(amount));
	        accountRepository.save(account);
	    }
		
	}

	

