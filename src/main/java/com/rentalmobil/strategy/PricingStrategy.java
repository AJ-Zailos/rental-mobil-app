package com.rentalmobil.strategy;

import java.math.BigDecimal;

public interface PricingStrategy {
    BigDecimal calculateFee(long days, BigDecimal dailyRate);
}