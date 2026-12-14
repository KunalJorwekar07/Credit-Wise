package com.example.demo.assesment;

import java.math.BigDecimal;
import java.math.RoundingMode;

import org.springframework.stereotype.Service;

@Service
public class DtiCalculator {
	
	
    public BigDecimal calculateExistingDti(
            BigDecimal monthlyIncome,
            BigDecimal existingEmi) {

        validateInputs(monthlyIncome, existingEmi);

        return existingEmi
                .multiply(new BigDecimal("100"))
                .divide(monthlyIncome, 2, RoundingMode.HALF_UP);
    }

    
    public BigDecimal calculateProjectedDti(
            BigDecimal monthlyIncome,
            BigDecimal existingEmi,
            BigDecimal newEmi) {

        validateInputs(monthlyIncome, existingEmi);

        if (newEmi == null || newEmi.signum() < 0) {
            throw new IllegalArgumentException(
                    "New EMI cannot be negative");
        }

        BigDecimal totalEmi = existingEmi.add(newEmi);

        return totalEmi
                .multiply(new BigDecimal("100"))
                .divide(monthlyIncome, 2, RoundingMode.HALF_UP);
    }

    
    private void validateInputs(
            BigDecimal monthlyIncome,
            BigDecimal existingEmi) {

        if (monthlyIncome == null || monthlyIncome.signum() <= 0) {
            throw new IllegalArgumentException(
                    "Monthly income must be greater than zero");
        }

        if (existingEmi == null || existingEmi.signum() < 0) {
            throw new IllegalArgumentException(
                    "Existing EMI cannot be negative");
        }
    }

}
