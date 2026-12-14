package com.example.demo.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.example.demo.assesment.EligibilityStatus;
import com.example.demo.assesment.RiskCategory;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Loan_Assessment")
@Getter
@Setter
@NoArgsConstructor
public class LoanAssessment {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "loan_application_id", nullable = false)
    private LoanApplication loanApplication;
    
    private BigDecimal monthlyEmi;

    private BigDecimal existingDti;

    private BigDecimal projectedDti;

    private BigDecimal totalMonthlyObligations;

    @Enumerated(EnumType.STRING)
    private RiskCategory riskCategory;

    @Enumerated(EnumType.STRING)
    private EligibilityStatus eligibilityStatus;

    private String decisionReason;

    private LocalDateTime assessedAt;
}
