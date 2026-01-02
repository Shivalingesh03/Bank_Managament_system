package com.tcs.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.dto.PaymentResponseDto;
import com.tcs.exception.CustomerNotFoundException;
import com.tcs.service.AdminPaymentService;

@RestController
@RequestMapping("/admin/payments")
public class AdminPaymentController {

    private final AdminPaymentService adminPaymentService;

    public AdminPaymentController(AdminPaymentService adminPaymentService) {
        this.adminPaymentService = adminPaymentService;
    }

    // View all payments
    @GetMapping
    public ResponseEntity<List<PaymentResponseDto>> getAllPayments() {
        return ResponseEntity.ok(adminPaymentService.getAllPayments());
    }

    // View payment by ID
    @GetMapping("/{paymentId}")
    public ResponseEntity<PaymentResponseDto> getPaymentById(
            @PathVariable int paymentId) throws CustomerNotFoundException {

        return ResponseEntity.ok(
                adminPaymentService.getPaymentById(paymentId));
    }
}
