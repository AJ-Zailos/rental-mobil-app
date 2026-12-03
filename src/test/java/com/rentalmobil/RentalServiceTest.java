package com.rentalmobil.test;

import com.rentalmobil.model.Rental;
import com.rentalmobil.strategy.LatePenaltyStrategy;
import com.rentalmobil.strategy.PricingStrategy;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class RentalServiceTest {

    @Test
    void testCalculateTotalPriceInclusiveThreeDays() {
        Rental rental = new Rental(
            1, 
            LocalDate.of(2026, 11, 20), 
            LocalDate.of(2026, 11, 22), 
            new BigDecimal("600000.00")
        );
        assertEquals(new BigDecimal("1800000.00"), rental.calculateTotalPrice());
    }

    @Test
    void testInvalidRentalDatesThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Rental(
                1, 
                LocalDate.of(2026, 11, 25), 
                LocalDate.of(2026, 11, 20), 
                new BigDecimal("600000.00")
            );
        });
    }

    @Test
    void testCalculateLatePenaltyTwoDays() {
        PricingStrategy penalty = new LatePenaltyStrategy();
        BigDecimal fee = penalty.calculateFee(2, new BigDecimal("600000.00"));
        assertEquals(new BigDecimal("1200000.00"), fee);
    }
}