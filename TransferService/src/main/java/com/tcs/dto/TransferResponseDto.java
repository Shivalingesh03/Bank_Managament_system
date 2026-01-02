package com.tcs.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TransferResponseDto {

    public Integer transferId;
    public Integer senderAccountId;
    public Integer receiverAccountId;
    public BigDecimal transferAmount;
    public String transferType;
    public String transferStatus;
    public LocalDate transferDate;
    public LocalDateTime createdAt;
}
