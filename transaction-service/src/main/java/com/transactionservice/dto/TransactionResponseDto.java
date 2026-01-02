package com.transactionservice.dto;



import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TransactionResponseDto {

    private Integer id;
    private Integer accountId;
    private BigDecimal amount;
    private String transactionType;
    private String transactionStatus;
}
