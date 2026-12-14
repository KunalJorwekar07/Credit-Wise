package com.example.demo.dto;

import java.math.BigDecimal;

import com.example.demo.entity.EmploymentType;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LoanApplicationDto {
	  @NotBlank
	    private String fullName;

	    @NotBlank
	    @Email
	    private String email;

	    @NotNull
	    private EmploymentType employmentType;

	    @NotNull
	    @Positive
	    private BigDecimal monthlyIncome;

	    @NotNull
	    private BigDecimal existingMonthlyEmi;

	    @NotNull
	    @Positive
	    private BigDecimal requestedLoanAmount;

	    @NotNull
	    @Min(1)
	    private Integer tenureMonths;
}
