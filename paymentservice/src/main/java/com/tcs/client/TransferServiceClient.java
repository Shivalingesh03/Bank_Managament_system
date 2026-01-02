package com.tcs.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.tcs.dto.TransferRequestDto;
import com.tcs.dto.TransferResponseDto;

import jakarta.validation.Valid;

@FeignClient(name="transfer-service", url="http://localhost:9005")
public interface TransferServiceClient {
	
	@PostMapping("/api/transfers")
	 
	    public ResponseEntity<TransferResponseDto> initiateTransfer(
	            @RequestBody TransferRequestDto request);
   
}
