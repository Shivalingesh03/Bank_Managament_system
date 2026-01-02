package com.tcs.service;

import com.tcs.dto.PaymentRequestDto;
import com.tcs.dto.PaymentResponseDto;
import com.tcs.exception.CustomerNotFoundException;

import java.util.List;

public interface PaymentService {

	List<PaymentResponseDto> getPaymentsByAccount(int accountId);

	PaymentResponseDto makePayment(PaymentRequestDto request) throws CustomerNotFoundException;

   
}
