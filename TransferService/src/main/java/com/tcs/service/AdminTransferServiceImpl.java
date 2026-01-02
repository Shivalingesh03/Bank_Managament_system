package com.tcs.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tcs.dto.TransferResponseDto;
import com.tcs.entity.Transfer;
import com.tcs.exception.CustomerNotFoundException;
import com.tcs.repository.TransferRepository;

@Service
@Transactional(readOnly = true)
public class AdminTransferServiceImpl implements AdminTransferService {

    private static final Logger log =
            LoggerFactory.getLogger(AdminTransferServiceImpl.class);

    private final TransferRepository transferRepository;

    public AdminTransferServiceImpl(TransferRepository transferRepository) {
        this.transferRepository = transferRepository;
    }

    @Override
    public List<TransferResponseDto> getAllTransfers() {

        log.info("Admin requested all transfers");

        return transferRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public TransferResponseDto getTransferById(Integer transferId) throws CustomerNotFoundException {

        log.info("Admin requested transfer with id {}", transferId);

        Transfer transfer = transferRepository.findById(transferId)
                .orElseThrow(() ->
                        new CustomerNotFoundException(
                                "Transfer not found with id: " + transferId));

        return mapToResponse(transfer);
    }

    private TransferResponseDto mapToResponse(Transfer transfer) {
        return TransferResponseDto.builder()
                .transferId(transfer.getTransferId())
                .senderAccountId(transfer.getSenderAccountId())
                .receiverAccountId(transfer.getReceiverAccountId())
                .transferAmount(transfer.getTransferAmount())
                .transferType(transfer.getTransferType())
                .transferStatus(transfer.getTransferStatus())
                .transferDate(transfer.getTransferDate())
                .createdAt(transfer.getCreatedAt())
                .build();
    }
}
