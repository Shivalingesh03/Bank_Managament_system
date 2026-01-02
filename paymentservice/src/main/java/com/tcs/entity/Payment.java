package com.tcs.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int paymentId;

    @Column(nullable = false)
    private int accountId;   // Logical link to Account Service

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal paymentAmount;

    @Column(nullable = false, length = 50)
    private String paymentMethod;   // UPI / CREDIT_CARD / NET_BANKING

    @Column(nullable = false, length = 30)
    private String paymentStatus;   // PENDING / SUCCESS / FAILED

    @Column(nullable = false)
    private LocalDateTime paymentDate;

    @Column(length = 255)
    private String description;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
	
}
