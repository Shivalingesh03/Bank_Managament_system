package com.bank.dto;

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
public class CustomerRequestDto {
    public String firstName;
    public String lastName;
    public String email;
    public String phoneNumber;
    public String address;
    public LocalDate dateOfBirth;
    public String identityDocumentNumber;
}
