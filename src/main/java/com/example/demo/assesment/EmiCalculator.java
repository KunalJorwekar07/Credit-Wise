package com.example.demo.assesment;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

import org.springframework.stereotype.Service;

@Service
public class EmiCalculator {

	  public BigDecimal calculateEmi(
	            BigDecimal principal,
	            BigDecimal annualInterestRate,
	            int tenureMonths) {

	        
	        if (principal == null || principal.signum() <= 0) {
	            throw new IllegalArgumentException(
	                "Loan amount must be greater than zero"
	            );
	        }

	        if (annualInterestRate == null ||
	                annualInterestRate.signum() < 0) {
	            throw new IllegalArgumentException(
	                "Interest rate cannot be negative"
	            );
	        }

	        if (tenureMonths <= 0) {
	            throw new IllegalArgumentException(
	                "Tenure must be greater than zero"
	            );
	        }

	        // Zero interest rate case
	        if (annualInterestRate.compareTo(BigDecimal.ZERO) == 0) {
	            return principal.divide(
	                BigDecimal.valueOf(tenureMonths),
	                2,
	                RoundingMode.HALF_UP
	            );
	        }

	        MathContext mc = new MathContext(
	            20, RoundingMode.HALF_UP
	        );

	       
	        BigDecimal monthlyRate =
	            annualInterestRate.divide(
	                new BigDecimal("1200"), mc
	            );

	        
	        BigDecimal onePlusRate =
	            BigDecimal.ONE.add(monthlyRate, mc);

	       
	        BigDecimal power =
	            onePlusRate.pow(tenureMonths, mc);

	        
	        BigDecimal numerator =
	            principal.multiply(monthlyRate, mc)
	                     .multiply(power, mc);

	        
	        BigDecimal denominator =
	            power.subtract(BigDecimal.ONE, mc);

	        
	        return numerator.divide(
	            denominator,
	            2,
	            RoundingMode.HALF_UP
	        );
	        
	  }
	
}
