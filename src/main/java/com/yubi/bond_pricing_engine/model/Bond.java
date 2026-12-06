
package com.yubi.bond_pricing_engine.model;

public class Bond {

    private double faceValue;
    private double couponRate;
    private double marketYield;
    private int yearsToMaturity;
    private int paymentsPerYear;

    public double getFaceValue() {
        return faceValue;
    }

    public void setFaceValue(double faceValue) {
        this.faceValue = faceValue;
    }

    public double getCouponRate() {
        return couponRate;
    }

    public void setCouponRate(double couponRate) {
        this.couponRate = couponRate;
    }

    public double getMarketYield() {
        return marketYield;
    }

    public void setMarketYield(double marketYield) {
        this.marketYield = marketYield;
    }

    public int getYearsToMaturity() {
        return yearsToMaturity;
    }

    public void setYearsToMaturity(int yearsToMaturity) {
        this.yearsToMaturity = yearsToMaturity;
    }

    public int getPaymentsPerYear() {
        return paymentsPerYear;
    }

    public void setPaymentsPerYear(int paymentsPerYear) {
        this.paymentsPerYear = paymentsPerYear;
    }
}
