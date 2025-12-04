package com.udla.testingpractices.service;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CommissionService {

    private final CommissionRateRepository repository;

    public CommissionService(CommissionRateRepository repository) {
        this.repository = repository;
    }

    public BigDecimal calculateCommission(BigDecimal amount) {
        if (amount == null) {
            throw new IllegalArgumentException("Amount cannot be null");
        }
        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Amount cannot be negative");
        }

        BigDecimal rate = repository.findRateForAmount(amount);

        return amount
                .multiply(rate)
                .setScale(2, RoundingMode.HALF_UP);
    }
}
