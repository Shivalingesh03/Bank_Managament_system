package com.tcs.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class PaymentResponseDto {

    public int paymentId;
    public int accountId;
    public BigDecimal paymentAmount;
    public String paymentMethod;
    public String paymentStatus;
    public LocalDateTime paymentDate;
    public LocalDateTime createdAt;
}
