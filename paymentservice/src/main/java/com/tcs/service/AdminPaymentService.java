package com.tcs.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.tcs.dto.PaymentResponseDto;
import com.tcs.exception.CustomerNotFoundException;

public interface AdminPaymentService {

    // View all payments (audit)
    List<PaymentResponseDto> getAllPayments();

    // View single payment
    PaymentResponseDto getPaymentById(int paymentId) throws CustomerNotFoundException;

    // Filter by status (PENDING / SUCCESS / FAILED)
    List<PaymentResponseDto> getPaymentsByStatus(String status);

    // Admin-only override for stuck payments
    PaymentResponseDto markPaymentFailed(int paymentId, String reason) throws CustomerNotFoundException;
}
