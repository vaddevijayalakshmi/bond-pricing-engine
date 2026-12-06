package com.yubi.bond_pricing_engine.calculator;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

public class BondCalculator {

    private static final MathContext MC =
            new MathContext(20, RoundingMode.HALF_EVEN);

    public BigDecimal calculatePrice(
            BigDecimal faceValue,
            BigDecimal couponRate,
            BigDecimal marketYield,
            int years) {

        if (faceValue == null || couponRate == null ||
                marketYield == null) {
            throw new IllegalArgumentException("Inputs cannot be null");
        }

        if (faceValue.compareTo(BigDecimal.ZERO) <= 0 ||
                couponRate.compareTo(BigDecimal.ZERO) < 0 ||
                marketYield.compareTo(BigDecimal.ZERO) < 0 ||
                years <= 0) {
            throw new IllegalArgumentException("Invalid bond inputs");
        }

        BigDecimal coupon = faceValue.multiply(couponRate, MC);
        BigDecimal price = BigDecimal.ZERO;

        for (int year = 1; year <= years; year++) {

            BigDecimal discountFactor = BigDecimal.ONE.add(marketYield)
                    .pow(year, MC);

            BigDecimal cashFlow = coupon;

            if (year == years) {
                cashFlow = cashFlow.add(faceValue, MC);
            }

            BigDecimal presentValue =
                    cashFlow.divide(discountFactor, MC);

            price = price.add(presentValue, MC);
        }

        return price.setScale(2, RoundingMode.HALF_EVEN);
    }
}