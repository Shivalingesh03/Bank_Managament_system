package com.accountservice.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.accountservice.dto.AccountRequestDto;
import com.accountservice.dto.AccountResponseDto;
import com.accountservice.entity.Account;
import com.accountservice.exception.AccountNotFoundException;
import com.accountservice.repository.AccountRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class AdminAccountServiceImpl implements AdminAccountService {

    private final AccountRepository accountRepository;

    public AdminAccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    
    public List<AccountResponseDto> getAllAccounts() {
        return accountRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
  
    public AccountResponseDto getAccountById(Integer accountId) {
        return accountRepository.findById(accountId)
                .map(this::mapToResponse)
                .orElseThrow(() -> new AccountNotFoundException(
                        "Account not found with id " + accountId));
    }

    @Override
    public AccountResponseDto updateAccount(Integer accountId, AccountRequestDto requestDto) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException(
                        "Account not found with id " + accountId));

        // Admin can override accountType
        account.setAccountType(requestDto.getAccountType());
        // Optionally, admin can adjust accountLimit here if business rules allow

        return mapToResponse(accountRepository.save(account));
    }

    @Override
    public void softDeleteAccount(Integer accountId) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException(
                        "Account not found with id " + accountId));

        account.setStatus("INACTIVE");
        accountRepository.save(account);
    }

    private AccountResponseDto mapToResponse(Account account) {
        return AccountResponseDto.builder()
                .accountId(account.getAccountId())
                .accountNumber(account.getAccountNumber())
                .customerId(account.getCustomerId())
                .accountType(account.getAccountType())
                .balance(account.getBalance())
                .status(account.getStatus())
                .accountLimit(account.getAccountLimit())
                .build();
    }

	
}
