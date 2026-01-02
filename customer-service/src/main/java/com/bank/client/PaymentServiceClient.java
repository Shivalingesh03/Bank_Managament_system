package com.bank.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.tcs.dto.PaymentRequestDto;
import com.tcs.dto.PaymentResponseDto;

@FeignClient(name="payment-client", url="http://localhost:9003")
public interface PaymentServiceClient {

	 @PostMapping("/api/payments")
	    public ResponseEntity<PaymentResponseDto> makePayment(
	            @RequestBody PaymentRequestDto paymentRequestDto);
	 
	 @GetMapping("/api/payments/account/{accountId}")
	    public ResponseEntity<List<PaymentResponseDto>> getPaymentsByAccount(
	            @PathVariable int accountId);
}