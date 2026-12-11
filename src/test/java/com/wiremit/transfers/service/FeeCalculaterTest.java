package com.wiremit.transfers.service;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FeeCalculatorTest {

    private final FeeCalculator calculator = new FeeCalculator();

    @Test
    void smallAmountUsesMinimumFee() {
        assertEquals(new BigDecimal("2.00"), calculator.calculateFee(new BigDecimal("10.00")));
    }

    @Test
    void fiftyAlsoUsesMinimumFee() {
        assertEquals(new BigDecimal("2.00"), calculator.calculateFee(new BigDecimal("50.00")));
    }

    @Test
    void justUnderThresholdUsesMinimumFee() {
        assertEquals(new BigDecimal("2.00"), calculator.calculateFee(new BigDecimal("66.67")));
    }

    @Test
    void hundredGivesThreePercent() {
        assertEquals(new BigDecimal("3.00"), calculator.calculateFee(new BigDecimal("100.00")));
    }

    @Test
    void thousandGivesThreePercent() {
        assertEquals(new BigDecimal("30.00"), calculator.calculateFee(new BigDecimal("1000.00")));
    }

    @Test
    void zeroShouldFail() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateFee(new BigDecimal("0")));
    }

    @Test
    void negativeShouldFail() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateFee(new BigDecimal("-5.00")));
    }
}