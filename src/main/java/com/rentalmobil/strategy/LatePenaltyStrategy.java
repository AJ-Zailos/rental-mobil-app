package com.rentalmobil.strategy;
import java.math.BigDecimal;

public class LatePenaltyStrategy implements PricingStrategy {
    @Override
    public BigDecimal calculateFee(long lateDays, BigDecimal dailyRate) {
        return dailyRate.multiply(BigDecimal.valueOf(lateDays));
    }
}