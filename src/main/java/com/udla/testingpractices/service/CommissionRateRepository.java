package com.udla.testingpractices.service;

import java.math.BigDecimal;

public interface CommissionRateRepository {
    BigDecimal findRateForAmount(BigDecimal amount);
}
