package com.wiremit.transfers.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import org.springframework.stereotype.Component;

@Component
public class FeeCalculator {

    public BigDecimal calculateFee(BigDecimal amount) {
        if (amount == null) {
            throw new IllegalArgumentException("Amount is required");
        }
        BigDecimal fee = amount.multiply(new BigDecimal("0.03"));
        if (fee.compareTo(new BigDecimal("2")) < 0) {
            fee = new BigDecimal("2");
        }
        return fee.setScale(2, RoundingMode.HALF_UP);
    }
}