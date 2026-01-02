package com.tcs.service;

import java.util.List;

import com.tcs.dto.TransferResponseDto;
import com.tcs.exception.CustomerNotFoundException;

public interface AdminTransferService {

    List<TransferResponseDto> getAllTransfers();

    TransferResponseDto getTransferById(Integer transferId) throws CustomerNotFoundException;
}

