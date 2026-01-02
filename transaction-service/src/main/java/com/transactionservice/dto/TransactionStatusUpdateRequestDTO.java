package com.transactionservice.dto;

import jakarta.validation.constraints.NotBlank;

public class TransactionStatusUpdateRequestDTO {

    @NotBlank(message = "Transaction status is required")
    private String status;

    private String updatedBy;

    // getters and setters
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
    }
}
