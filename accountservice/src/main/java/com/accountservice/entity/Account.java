package com.accountservice.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@Entity
@Table(name = "accounts")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, unique = true)
//    @Pattern(
//        regexp = "^[0-9]{10,12}$",
//        message = "Account number must be numeric and 10 to 12 digits long"
//    )
    private Integer accountId;

    @Column(nullable = false, unique = true)
    private Long accountNumber;

    @Column(nullable = false)
    private Integer customerId;

    @Column(nullable = false, length = 20)
    private String accountType;

    @Column(nullable = false)
    private BigDecimal balance;

    @Column(nullable = false, length = 20)
    private String status;

    @Column(precision = 15, scale = 2)
    private BigDecimal accountLimit;
    
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal minimumBalance;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

