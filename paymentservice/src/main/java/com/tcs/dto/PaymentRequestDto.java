package com.tcs.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class PaymentRequestDto {

    public int accountId;
    public BigDecimal paymentAmount;
    public String paymentMethod;   // UPI / CREDIT_CARD / NET_BANKING
    public String description;
}
