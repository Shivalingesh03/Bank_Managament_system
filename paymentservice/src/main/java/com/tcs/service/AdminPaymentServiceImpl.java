package com.tcs.service;

import java.time.LocalDateTime;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tcs.dto.PaymentResponseDto;
import com.tcs.entity.Payment;
import com.tcs.exception.CustomerNotFoundException;
import com.tcs.repository.PaymentRepository;

@Service
@Transactional
public class AdminPaymentServiceImpl implements AdminPaymentService {

    private static final Logger log =
            LoggerFactory.getLogger(AdminPaymentServiceImpl.class);

    private final PaymentRepository paymentRepository;

    public AdminPaymentServiceImpl(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    /* ---------- View All Payments ---------- */
    @Transactional(readOnly = true)
    public List<PaymentResponseDto> getAllPayments() {

        log.info("Admin requested all payments");

        return paymentRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    /* ---------- View Payment By ID ---------- */
    @Transactional(readOnly = true)
    public PaymentResponseDto getPaymentById(int paymentId) throws CustomerNotFoundException {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() ->
                        new CustomerNotFoundException(
                                "Payment not found with id: " + paymentId));

        return mapToResponse(payment);
    }

    /* ---------- Filter Payments By Status ---------- */
    @Transactional(readOnly = true)
    public List<PaymentResponseDto> getPaymentsByStatus(String status) {

        return paymentRepository.findByPaymentStatus(status)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    /* ---------- Admin Override: Mark FAILED ---------- */
    public PaymentResponseDto markPaymentFailed(int paymentId, String reason) throws CustomerNotFoundException {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() ->
                        new CustomerNotFoundException(
                                "Payment not found with id: " + paymentId));

        if (!"PENDING".equals(payment.getPaymentStatus())) {
            throw new IllegalStateException(
                    "Only PENDING payments can be marked as FAILED");
        }

        log.warn("Admin marking payment {} as FAILED. Reason: {}",
                paymentId, reason);

        payment.setPaymentStatus("FAILED");
        payment.setUpdatedAt(LocalDateTime.now());

        return mapToResponse(payment);
    }

    /* ---------- Mapper ---------- */
    private PaymentResponseDto mapToResponse(Payment payment) {
        return PaymentResponseDto.builder()
                .paymentId(payment.getPaymentId())
                .accountId(payment.getAccountId())
                .paymentAmount(payment.getPaymentAmount())
                .paymentMethod(payment.getPaymentMethod())
                .paymentStatus(payment.getPaymentStatus())
                .paymentDate(payment.getPaymentDate())
                .createdAt(payment.getCreatedAt())
                .build();
    }
}
