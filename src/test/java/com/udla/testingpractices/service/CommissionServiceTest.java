package com.udla.testingpractices.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CommissionServiceTest {

    @Mock
    CommissionRateRepository repository;

    @InjectMocks
    CommissionService service;

    @Test
    void givenAmountJustBelow1000_usesTier1Rate() {
        BigDecimal amount = new BigDecimal("999.99");
        when(repository.findRateForAmount(amount)).thenReturn(new BigDecimal("0.01"));

        BigDecimal commission = service.calculateCommission(amount);

        assertEquals(new BigDecimal("10.00"), commission);
        verify(repository).findRateForAmount(amount);
    }

    @Test
    void givenAmountExactly1000_usesTier2Rate() {
        BigDecimal amount = new BigDecimal("1000.00");
        when(repository.findRateForAmount(amount)).thenReturn(new BigDecimal("0.015"));

        BigDecimal commission = service.calculateCommission(amount);

        assertEquals(new BigDecimal("15.00"), commission);
    }

    @Test
    void roundingIsHalfUpToTwoDecimals() {
        BigDecimal amount = new BigDecimal("100.10");
        when(repository.findRateForAmount(amount)).thenReturn(new BigDecimal("0.015"));

        BigDecimal commission = service.calculateCommission(amount);

        assertEquals(new BigDecimal("1.50"), commission);
    }

    @Test
    void negativeAmountThrowsException() {
        BigDecimal amount = new BigDecimal("-1.00");

        assertThrows(IllegalArgumentException.class, () ->
                service.calculateCommission(amount)
        );
        verifyNoInteractions(repository);
    }

    @Test
    void nullAmountThrowsException() {
        assertThrows(IllegalArgumentException.class, () ->
                service.calculateCommission(null)
        );
        verifyNoInteractions(repository);
    }
}
