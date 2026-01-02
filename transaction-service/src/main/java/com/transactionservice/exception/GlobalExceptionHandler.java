package com.transactionservice.exception;

import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorInfo> handleResourceNotFound(
            ResourceNotFoundException ex,
            HttpServletRequest request) {

        ErrorInfo errorInfo = new ErrorInfo(
                "TRANSACTION_NOT_FOUND",
                ex.getMessage(),
                request.getRequestURI()
        );

        return new ResponseEntity<>(errorInfo, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorInfo> handleValidationException(
            MethodArgumentNotValidException ex,
            HttpServletRequest request) {

        String errorMessage = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining(", "));

        ErrorInfo errorInfo = new ErrorInfo(
                "VALIDATION_FAILED",
                errorMessage,
                request.getRequestURI()
        );

        return new ResponseEntity<>(errorInfo, HttpStatus.BAD_REQUEST);
    }

    // ✅ ADD THIS
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<ErrorInfo> handleIllegalStateException(
            IllegalStateException ex,
            HttpServletRequest request) {

        ErrorInfo errorInfo = new ErrorInfo(
                "INVALID_TRANSACTION_STATE",
                ex.getMessage(),
                request.getRequestURI()
        );

        return new ResponseEntity<>(errorInfo, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorInfo> handleGenericException(
            Exception ex,
            HttpServletRequest request) {

        ErrorInfo errorInfo = new ErrorInfo(
                "INTERNAL_SERVER_ERROR",
                "An unexpected error occurred",
                request.getRequestURI()
        );

        return new ResponseEntity<>(errorInfo, HttpStatus.INTERNAL_SERVER_ERROR);
    }
    
    @ExceptionHandler(InvalidTransactionStateException.class)
    public ResponseEntity<ErrorInfo> handleInvalidTransactionState(
            InvalidTransactionStateException ex,
            HttpServletRequest request) {

        ErrorInfo errorInfo = new ErrorInfo(
                "INVALID_TRANSACTION_STATE",
                ex.getMessage(),
                request.getRequestURI()
        );

        return new ResponseEntity<>(errorInfo, HttpStatus.BAD_REQUEST);
    }

}
