package com.bank.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log =
            LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<ErrorInfo> handleCustomerNotFound(CustomerNotFoundException ex) {

        log.warn("Customer not found: {}", ex.getMessage());

        return ResponseEntity.badRequest()
                .body(new ErrorInfo(ex.getMessage(), LocalDateTime.now()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorInfo> handleValidationErrors(
            MethodArgumentNotValidException ex) {

        String errorMessage = ex.getBindingResult()
                .getFieldErrors()
                .get(0)
                .getDefaultMessage();

        log.warn("Validation failed: {}", errorMessage);

        return ResponseEntity.badRequest()
                .body(new ErrorInfo(errorMessage, LocalDateTime.now()));
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<ErrorInfo> handleIllegalState(IllegalStateException ex) {

        log.warn("Illegal state operation: {}", ex.getMessage());

        return ResponseEntity.badRequest()
                .body(new ErrorInfo(ex.getMessage(), LocalDateTime.now()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorInfo> handleGenericException(Exception ex) {

        log.error("Unhandled exception occurred", ex);

        return ResponseEntity.internalServerError()
                .body(new ErrorInfo("Internal server error", LocalDateTime.now()));
    }
}
