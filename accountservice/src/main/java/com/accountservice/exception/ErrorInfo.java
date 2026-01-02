package com.accountservice.exception;

import java.time.LocalDateTime;

public class ErrorInfo {

    private String errorCode;
    private String errorMessage;
    private LocalDateTime timestamp = LocalDateTime.now();

    public String getErrorCode() {
		return errorCode;
	}

	public String getErrorMessage() {
		return errorMessage;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public ErrorInfo(String errorCode, String errorMessage) {
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
    }

    // getters
}
