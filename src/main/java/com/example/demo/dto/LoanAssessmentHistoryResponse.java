package com.example.demo.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.example.demo.assesment.EligibilityStatus;
import com.example.demo.assesment.RiskCategory;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;





@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LoanAssessmentHistoryResponse {

    private Long id;

    private Long loanApplicationId;

    private BigDecimal monthlyEmi;

    private BigDecimal existingDti;

    private BigDecimal projectedDti;

    private BigDecimal totalMonthlyObligations;

    private RiskCategory riskCategory;

    private EligibilityStatus eligibilityStatus;

    private String decisionReason;

    private LocalDateTime assessedAt;
}