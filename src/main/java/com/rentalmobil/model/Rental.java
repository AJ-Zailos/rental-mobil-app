package com.rentalmobil.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Rental {
    private int rentalId;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal dailyRateApplied;
    private String rentalStatus; // Variabel ini sekarang aman

    public Rental(int rentalId, LocalDate startDate, LocalDate endDate, BigDecimal dailyRateApplied) {
        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("End date tidak boleh sebelum start date");
        }
        this.rentalId = rentalId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.dailyRateApplied = dailyRateApplied;
        this.rentalStatus = "booked"; // Default value
    }

    public long calculateDurationDays() {
        return ChronoUnit.DAYS.between(startDate, endDate) + 1; 
    }

    public BigDecimal calculateTotalPrice() {
        long days = calculateDurationDays();
        return dailyRateApplied.multiply(BigDecimal.valueOf(days));
    }
    
    // --- GETTER & SETTER (Membuat variabel dianggap "kepake" oleh IDE) ---
    public int getRentalId() { return rentalId; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public BigDecimal getDailyRateApplied() { return dailyRateApplied; }
    public String getRentalStatus() { return rentalStatus; }
    public void setRentalStatus(String rentalStatus) { this.rentalStatus = rentalStatus; }
}