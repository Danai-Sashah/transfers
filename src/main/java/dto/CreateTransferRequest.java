package com.wiremit.transfers.dto;

import java.math.BigDecimal;

public class CreateTransferRequest {
    private Long customerId;
    private Long recipientId;
    private BigDecimal amount;

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }
    public Long getRecipientId() { return recipientId; }
    public void setRecipientId(Long recipientId) { this.recipientId = recipientId; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
}