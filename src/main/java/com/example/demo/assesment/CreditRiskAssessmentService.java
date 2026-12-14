package com.example.demo.assesment;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.example.demo.dto.LoanAssessmentResponse;
import com.example.demo.entity.LoanApplication;


@Service
public class CreditRiskAssessmentService {

    private final EmiCalculator emiCalculator;
    private final DtiCalculator dtiCalculator;
    private final BigDecimal annualInterestRate;

    public CreditRiskAssessmentService(
            EmiCalculator emiCalculator,
            DtiCalculator dtiCalculator,
            @Value("${creditwise.loan.annual-interest-rate:12}")
            BigDecimal annualInterestRate) {

        this.emiCalculator = emiCalculator;
        this.dtiCalculator = dtiCalculator;
        this.annualInterestRate = annualInterestRate;
    }

    public LoanAssessmentResponse assess(LoanApplication application) {

        
        BigDecimal monthlyEmi = emiCalculator.calculateEmi(
                application.getRequestedLoanAmount(),
                annualInterestRate,
                application.getTenureMonths()
        );

       
        BigDecimal existingDti = dtiCalculator.calculateExistingDti(
                application.getMonthlyIncome(),
                application.getExistingMonthlyEmi()
        );

        
        BigDecimal projectedDti = dtiCalculator.calculateProjectedDti(
                application.getMonthlyIncome(),
                application.getExistingMonthlyEmi(),
                monthlyEmi
        );

       
        BigDecimal totalObligations =
                application.getExistingMonthlyEmi().add(monthlyEmi);

     
        RiskCategory riskCategory;
        String message;

        if (projectedDti.compareTo(new BigDecimal("30")) <= 0) {
            riskCategory = RiskCategory.LOW;
            message = "Applicant has a relatively low debt burden.";
        } else if (projectedDti.compareTo(new BigDecimal("40")) <= 0) {
            riskCategory = RiskCategory.MEDIUM;
            message = "Applicant has a moderate debt burden.";
        } else {
            riskCategory = RiskCategory.HIGH;
            message = "Applicant has a high debt burden.";
        }

     
        return new LoanAssessmentResponse(
                monthlyEmi,
                existingDti,
                projectedDti,
                totalObligations,
                riskCategory,
                message
        );
    }
}