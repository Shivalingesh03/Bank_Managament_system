package com.bank.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.tcs.dto.TransferResponseDto;

@FeignClient(name = "transfer-service",url="http://localhost:9005")
public interface AdminTransferFeignClient {

    @GetMapping("/admin/transfers")
    ResponseEntity<List<TransferResponseDto>> getAllTransfers();

    @GetMapping("/admin/transfers/{transferId}")
    ResponseEntity<TransferResponseDto> getTransferById(
            @PathVariable Integer transferId);
}
