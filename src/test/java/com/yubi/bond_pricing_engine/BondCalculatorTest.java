package com.yubi.bond_pricing_engine;

import com.yubi.bond_pricing_engine.calculator.BondCalculator;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class BondCalculatorTest {

    @Test
    void shouldCalculateBondPrice() {

        BondCalculator calculator = new BondCalculator();

        BigDecimal price = calculator.calculatePrice(
                new BigDecimal("10000"),
                new BigDecimal("0.08"),
                new BigDecimal("0.10"),
                5
        );

        assertEquals(new BigDecimal("9241.84"), price);
    }

    @Test
    void shouldRejectNegativeFaceValue() {

        BondCalculator calculator = new BondCalculator();

        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculatePrice(
                        new BigDecimal("-10000"),
                        new BigDecimal("0.08"),
                        new BigDecimal("0.10"),
                        5
                )
        );
    }
}