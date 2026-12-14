package com.example.demo.assesment;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.LoanAssessmentResponse;
import com.example.demo.dto.LoanEligibilityResponse;
import com.example.demo.entity.LoanApplication;
import com.example.demo.entity.LoanAssessment;
import com.example.demo.repository.LoanAssesmentRepo;


@Service
public class LoanEligibilityService {

    private final CreditRiskAssessmentService assessmentService;
    private final LoanAssesmentRepo assessmentRepository;

    public LoanEligibilityService(
            CreditRiskAssessmentService assessmentService,
            LoanAssesmentRepo assessmentRepository) {

        this.assessmentService = assessmentService;
        this.assessmentRepository = assessmentRepository;
    }

    @Transactional
    public LoanEligibilityResponse checkEligibility(
            LoanApplication application) {

        // Step 1: Calculate financial assessment
        LoanAssessmentResponse assessment =
                assessmentService.assess(application);

        // Step 2: Get projected DTI
        BigDecimal projectedDti = assessment.getProjectedDti();

        // Step 3: Make eligibility decision
        EligibilityStatus status;
        String reason;

        if (projectedDti.compareTo(new BigDecimal("40")) <= 0) {

            status = EligibilityStatus.ELIGIBLE;
            reason = "Projected DTI is within the demo eligibility limit.";

        } else {

            status = EligibilityStatus.NOT_ELIGIBLE;
            reason = "Projected DTI exceeds the demo eligibility limit of 40%.";
        }

        // Step 4: Create assessment entity
        LoanAssessment savedAssessment = new LoanAssessment();

        savedAssessment.setLoanApplication(application);
        savedAssessment.setMonthlyEmi(assessment.getMonthlyEmi());
        savedAssessment.setExistingDti(assessment.getExistingDti());
        savedAssessment.setProjectedDti(assessment.getProjectedDti());
        savedAssessment.setTotalMonthlyObligations(
                assessment.getTotalMonthlyObligations());

        savedAssessment.setRiskCategory(assessment.getRiskCategory());
        savedAssessment.setEligibilityStatus(status);
        savedAssessment.setDecisionReason(reason);
        savedAssessment.setAssessedAt(LocalDateTime.now());

        // Step 5: Save in MySQL
        assessmentRepository.save(savedAssessment);

        // Step 6: Return API response
        return new LoanEligibilityResponse(
                status,
                reason,
                assessment
        );
    }
}