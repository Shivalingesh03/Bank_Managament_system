package com.accountservice.service;

import java.util.List;

import com.accountservice.dto.AccountRequestDto;
import com.accountservice.dto.AccountResponseDto;

public interface AdminAccountService {

    List<AccountResponseDto> getAllAccounts();

    AccountResponseDto getAccountById(Integer accountId);

    AccountResponseDto updateAccount(Integer accountId, AccountRequestDto requestDto);

    void softDeleteAccount(Integer accountId); // admin-only
}
