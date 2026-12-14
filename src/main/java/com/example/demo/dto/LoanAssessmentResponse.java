package com.example.demo.dto;

import java.math.BigDecimal;

import com.example.demo.assesment.RiskCategory;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LoanAssessmentResponse {

    private BigDecimal monthlyEmi;

    private BigDecimal existingDti;

    private BigDecimal projectedDti;

    private BigDecimal totalMonthlyObligations;

    private RiskCategory riskCategory;

    private String assessmentMessage;
}
