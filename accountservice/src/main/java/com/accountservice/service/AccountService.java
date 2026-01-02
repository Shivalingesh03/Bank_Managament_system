package com.accountservice.service;


import java.math.BigDecimal;
import java.util.List;

import com.accountservice.dto.AccountRequestDto;
import com.accountservice.dto.AccountResponseDto;
import com.accountservice.exception.AccountAlreadyExistsException;

import jakarta.validation.Valid;

public interface AccountService {

    AccountResponseDto createAccount(AccountRequestDto requestDto) throws AccountAlreadyExistsException;

    AccountResponseDto getAccountById(Integer accountId);

    List<AccountResponseDto> getAllAccounts(); // internal pagination

    AccountResponseDto updateAccount(Integer accountId, AccountRequestDto requestDto);

    //void deleteAccount(Integer accountId); // soft delete

	void closeAccount(Integer accountId);

	BigDecimal getBalance(int id);

	void debit(Integer accountId, @Valid BigDecimal amount);

	void credit(Integer accountId, @Valid BigDecimal amount);
}
