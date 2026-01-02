package com.bank.exception;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ErrorInfo {
    private String message;
    private LocalDateTime timestamp;
}

