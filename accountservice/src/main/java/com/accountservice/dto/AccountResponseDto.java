package com.accountservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AccountResponseDto {

    private Integer accountId;
    private Long accountNumber;
    private Integer customerId;
    private String accountType;
    private BigDecimal balance;
    private String status;
    private BigDecimal accountLimit;

}
