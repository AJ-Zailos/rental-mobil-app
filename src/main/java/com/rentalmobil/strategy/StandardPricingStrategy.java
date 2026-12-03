package com.rentalmobil.strategy;
import java.math.BigDecimal;

public class StandardPricingStrategy implements PricingStrategy {
    @Override
    public BigDecimal calculateFee(long days, BigDecimal dailyRate) {
        return dailyRate.multiply(BigDecimal.valueOf(days));
    }
}