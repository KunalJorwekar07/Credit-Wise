package com.example.demo.assesment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

public class CalculatorTest {
	
	
	@Test
	void CalculateEmi() {
		
		EmiCalculator emi = new EmiCalculator();
		BigDecimal res = emi.calculateEmi(new BigDecimal("300000"), new BigDecimal("12"), 36);
		
		System.out.println("Caluclate EMI is ---  " + res);
		
		assertEquals(
	            new BigDecimal("9964.29"),
	            emi
	        );
	}

}
