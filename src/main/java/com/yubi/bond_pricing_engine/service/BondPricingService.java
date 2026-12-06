
package com.yubi.bond_pricing_engine.service;

import com.yubi.bond_pricing_engine.model.Bond;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class BondPricingService {

    public double calculateBondPrice(Bond bond) {

        if (bond == null) {
            throw new IllegalArgumentException("Bond details are required");
        }

        if (bond.getFaceValue() <= 0) {
            throw new IllegalArgumentException("Face value must be greater than zero");
        }

        if (bond.getCouponRate() < 0) {
            throw new IllegalArgumentException("Coupon rate cannot be negative");
        }

        if (bond.getMarketYield() < 0) {
            throw new IllegalArgumentException("Market yield cannot be negative");
        }

        if (bond.getYearsToMaturity() <= 0) {
            throw new IllegalArgumentException("Years to maturity must be greater than zero");
        }

        if (bond.getPaymentsPerYear() <= 0) {
            throw new IllegalArgumentException("Payments per year must be greater than zero");
        }

        double faceValue = bond.getFaceValue();
        double couponRate = bond.getCouponRate() / 100;
        double marketYield = bond.getMarketYield() / 100;

        int years = bond.getYearsToMaturity();
        int payments = bond.getPaymentsPerYear();

        double couponPayment = faceValue * couponRate / payments;
        double periodicYield = marketYield / payments;
        int totalPayments = years * payments;

        double price = 0;

        for (int i = 1; i <= totalPayments; i++) {
            price += couponPayment /
                    Math.pow(1 + periodicYield, i);
        }

        price += faceValue /
                Math.pow(1 + periodicYield, totalPayments);

        return BigDecimal.valueOf(price)
                .setScale(2, RoundingMode.HALF_UP)
                .doubleValue();
    }
}
