package com.wiremit.transfers.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import org.springframework.stereotype.Component;

@Component
public class FeeCalculator {

    private static final BigDecimal RATE = new BigDecimal("0.03");
    private static final BigDecimal MIN_FEE = new BigDecimal("2.00");

    public BigDecimal calculateFee(BigDecimal amount) {
        if (amount == null) {
            throw new IllegalArgumentException("Amount cannot be null");
        }
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }

        BigDecimal fee = amount.multiply(RATE);
        fee = fee.setScale(2, RoundingMode.HALF_UP);

        if (fee.compareTo(MIN_FEE) < 0) {
            return MIN_FEE;
        }
        return fee;
    }
}