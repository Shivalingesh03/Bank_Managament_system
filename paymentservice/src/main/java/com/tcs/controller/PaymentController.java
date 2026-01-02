package com.tcs.controller;

import com.tcs.dto.PaymentRequestDto;
import com.tcs.dto.PaymentResponseDto;
import com.tcs.exception.CustomerNotFoundException;
import com.tcs.service.PaymentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    // Make a payment
    @PostMapping
    public ResponseEntity<PaymentResponseDto> makePayment(
            @RequestBody PaymentRequestDto request) throws CustomerNotFoundException {

        return ResponseEntity.ok(paymentService.makePayment(request));
    }

    // View payments for an account
    @GetMapping("/account/{accountId}")
    public ResponseEntity<List<PaymentResponseDto>> getPaymentsByAccount(
            @PathVariable int accountId) {

        return ResponseEntity.ok(
                paymentService.getPaymentsByAccount((int) accountId));
    }
}

