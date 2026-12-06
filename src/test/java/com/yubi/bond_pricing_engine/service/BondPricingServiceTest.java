package com.yubi.bond_pricing_engine.service;

import com.yubi.bond_pricing_engine.model.Bond;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BondPricingServiceTest {

    private final BondPricingService service = new BondPricingService();

    @Test
    void shouldCalculateBondPrice() {
        Bond bond = new Bond();
        bond.setFaceValue(1000);
        bond.setCouponRate(5);
        bond.setMarketYield(4);
        bond.setYearsToMaturity(5);
        bond.setPaymentsPerYear(2);

        double price = service.calculateBondPrice(bond);
        assertEquals(1044.91, price, 0.01);
    }

    @Test
    void shouldCalculateParValueBond() {
        Bond bond = new Bond();
        bond.setFaceValue(1000);
        bond.setCouponRate(5);
        bond.setMarketYield(5);
        bond.setYearsToMaturity(5);
        bond.setPaymentsPerYear(1);

        double price = service.calculateBondPrice(bond);
        assertEquals(1000.00, price, 0.01);
    }

    @Test
    void shouldRejectNegativeFaceValue() {
        Bond bond = new Bond();
        bond.setFaceValue(-1000);

        assertThrows(IllegalArgumentException.class,
                () -> service.calculateBondPrice(bond));
    }

    @Test
    void shouldRejectZeroPaymentsPerYear() {
        Bond bond = new Bond();
        bond.setFaceValue(1000);
        bond.setPaymentsPerYear(0);

        assertThrows(IllegalArgumentException.class,
                () -> service.calculateBondPrice(bond));
    }

    @Test
    void shouldRejectNullBond() {
        assertThrows(IllegalArgumentException.class,
                () -> service.calculateBondPrice(null));
    }
}