package com.tcs.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TransferRequestDto {

    public Integer senderAccountId;
    public Integer receiverAccountId;
    public BigDecimal transferAmount;
    public String transferType; // NEFT / RTGS / DEBIT_CARD / CREDIT_CARD
}
