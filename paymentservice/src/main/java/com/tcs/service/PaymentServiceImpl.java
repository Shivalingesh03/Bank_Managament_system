package com.tcs.service;

import com.accountservice.dto.AccountResponseDto;
import com.accountservice.dto.DebitRequestDto;
import com.tcs.client.AccountClient;
import com.tcs.client.TransactionServiceClient;
import com.tcs.client.TransferServiceClient;
import com.tcs.dto.PaymentRequestDto;
import com.tcs.dto.PaymentResponseDto;
import com.tcs.entity.Payment;
import com.tcs.exception.CustomerNotFoundException;
import com.tcs.exception.ResourceNotFoundException;
import com.tcs.repository.PaymentRepository;
import com.tcs.service.PaymentService;


import jakarta.transaction.Transactional;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service

public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final AccountClient accountClient;

    public PaymentServiceImpl(PaymentRepository paymentRepository,
                              AccountClient accountClient) {
        this.paymentRepository = paymentRepository;
        this.accountClient = accountClient;
    }

    @Override
    public PaymentResponseDto makePayment(PaymentRequestDto request) throws CustomerNotFoundException {

        // 1️⃣ Validate payment amount
        if (request.getPaymentAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Invalid payment amount");
        }

        // 2️⃣ Fetch sender account
        AccountResponseDto sender =
                accountClient.getAccountById(request.getAccountId()).getBody();
        if (sender == null) throw new IllegalStateException("Sender account not found");
        if (!"ACTIVE".equals(sender.getStatus())) throw new IllegalStateException("Sender account inactive");
        if (sender.getAccountLimit() != null &&
                request.getPaymentAmount().compareTo(sender.getAccountLimit()) > 0)
            throw new IllegalStateException("Sender account limit exceeded");
        if (sender.getBalance().compareTo(request.getPaymentAmount()) < 0)
            throw new IllegalStateException("Insufficient balance in sender account");

        // 3️⃣ Fetch receiver account
        AccountResponseDto receiver =
                accountClient.getAccountById(request.getAccountId()).getBody();
        if (receiver == null) throw new IllegalStateException("Receiver account not found");
        if (!"ACTIVE".equals(receiver.getStatus())) throw new IllegalStateException("Receiver account inactive");

        // 4️⃣ Payment method check
        if (!isAllowedPaymentMethod(request.getPaymentMethod()))
            throw new IllegalStateException("Unsupported payment method");

        // 5️⃣ Create payment record (PENDING)
        Payment payment = Payment.builder()
                .accountId(request.getAccountId())
                .paymentAmount(request.getPaymentAmount())
                .paymentMethod(request.getPaymentMethod())
                .paymentStatus("PENDING")
                .paymentDate(LocalDateTime.now())
                .createdAt(LocalDateTime.now())
                .build();

        paymentRepository.save(payment);

        try {
            // 6️⃣ Debit sender
            accountClient.debitAmount(request.getAccountId(),
                    new DebitRequestDto(request.getPaymentAmount()));

            // 7️⃣ Credit receiver
            accountClient.creditAmount(request.getAccountId(),
                    request.getPaymentAmount());

            // 8️⃣ Mark payment SUCCESS
            payment.setPaymentStatus("SUCCESS");

        } catch (Exception ex) {
            payment.setPaymentStatus("FAILED");
            throw new IllegalStateException("Payment failed: " + ex.getMessage());
        }

        return mapToResponse(payment);
    }
    
    
    
    
    

    @Override
    
    public List<PaymentResponseDto> getPaymentsByAccount(int accountId) {

        return paymentRepository.findByAccountId(accountId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    /* ---------- Helpers ---------- */

    private boolean isAllowedPaymentMethod(String method) {
        return method != null &&
                (method.equals("UPI")
                        || method.equals("CREDIT_CARD")
                        || method.equals("NET_BANKING"));
    }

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
