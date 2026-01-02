package com.bank.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.tcs.dto.PaymentResponseDto;

@FeignClient(name = "payment-service",url="http://localhost:9003")
public interface AdminPaymentFeignClient {

    @GetMapping("/admin/payments")
    List<PaymentResponseDto> getAllPayments();

    @GetMapping("/admin/payments/{paymentId}")
    PaymentResponseDto getPaymentById(
            @PathVariable Integer paymentId);
}
