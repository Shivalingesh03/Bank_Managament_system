package com.tcs.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Table(name = "transfers")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Transfer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer transferId;

    @Column(nullable = false)
    private Integer senderAccountId;

    @Column(nullable = false)
    private Integer receiverAccountId;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal transferAmount;

    @Column(nullable = false, length = 20)
    private String transferType;   // NEFT / RTGS / DEBIT_CARD / CREDIT_CARD

    @Column(nullable = false, length = 20)
    private String transferStatus; // INITIATED / SUCCESS / FAILED

    @Column(nullable = false)
    private LocalDate transferDate;

    private LocalDateTime createdAt;

	
}
