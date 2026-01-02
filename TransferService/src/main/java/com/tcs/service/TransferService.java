package com.tcs.service;



import java.util.List;

import com.tcs.dto.TransferRequestDto;
import com.tcs.dto.TransferResponseDto;
import com.tcs.exception.CustomerNotFoundException;

public interface TransferService {

    TransferResponseDto initiateTransfer(TransferRequestDto request) throws CustomerNotFoundException;

    List<TransferResponseDto> getTransfersBySender(Integer accountId);

    List<TransferResponseDto> getTransfersByReceiver(Integer accountId);
}
