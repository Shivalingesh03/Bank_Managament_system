package com.bank.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.bank.service.AdminCustomerService;
import com.tcs.dto.PaymentResponseDto;


@RestController
@RequestMapping("/api/admin/customers/payments")
public class AdminCustomerPaymentController {

    private final AdminCustomerService adminCustomerService;

    public AdminCustomerPaymentController(
            AdminCustomerService adminCustomerService) {
        this.adminCustomerService = adminCustomerService;
    }

    /* -------- GET ALL PAYMENTS (ADMIN) -------- */
    @GetMapping
    public List<PaymentResponseDto> getAllPayments() {
        return adminCustomerService.getAllPayments();
    }

    /* -------- GET PAYMENT BY ID -------- */
    @GetMapping("/{paymentId}")
    public PaymentResponseDto getPaymentById(
            @PathVariable Integer paymentId) throws Exception {

        return adminCustomerService.getPaymentById(paymentId);
    }
}
