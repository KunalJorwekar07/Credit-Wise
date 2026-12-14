package com.example.demo.assesment;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

public class DtiTest {
	
	@Test
	void DtiTesting() {
		DtiCalculator dti = new DtiCalculator();
		
		BigDecimal res = dti.calculateExistingDti(new BigDecimal("60000"),new  BigDecimal("10000"));
		
		System.out.println(res);
	}
	
	@Test
	void DtiTestingProjected() {
		DtiCalculator dti = new DtiCalculator();
		
		BigDecimal res = dti.calculateProjectedDti(new BigDecimal("60000"),new  BigDecimal("10000") , new BigDecimal("9964.29"));
		
		System.out.println(res);
	}

}
