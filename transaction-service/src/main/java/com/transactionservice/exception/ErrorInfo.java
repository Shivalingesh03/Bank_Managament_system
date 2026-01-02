package com.transactionservice.exception;

import java.time.LocalDateTime;

public class ErrorInfo {

    private String errorCode;
    private String errorMessage;
    private LocalDateTime timestamp;
    private String path;

    public ErrorInfo(String errorCode, String errorMessage, String path) {
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
        this.timestamp = LocalDateTime.now();
        this.path = path;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getPath() {
        return path;
    }
}
