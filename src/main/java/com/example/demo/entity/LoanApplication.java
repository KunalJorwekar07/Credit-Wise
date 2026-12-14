package com.example.demo.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LoanApplication {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String FullName;
	private String email;
	
	@Enumerated(EnumType.STRING)
	private EmploymentType employeetype;
	
	 private BigDecimal monthlyIncome;

	    private BigDecimal existingMonthlyEmi;

	    private BigDecimal requestedLoanAmount;

	    private Integer tenureMonths;

	    @Enumerated(EnumType.STRING)
	    private ApplicationStatus status;

	    private LocalDateTime createdAt;


}
