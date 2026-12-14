package com.example.demo.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.dto.LoanAssessmentHistoryResponse;
import com.example.demo.entity.LoanAssessment;
import com.example.demo.repository.LoanAssesmentRepo;

import jakarta.transaction.Transactional;

@Service
public class LoanAssessmentService {
	
	private final LoanAssesmentRepo repo;
	
	public LoanAssessmentService(LoanAssesmentRepo repo) {
		this.repo = repo;
	}
	
	 @Transactional
	    public Page<LoanAssessmentHistoryResponse> getAssessmentHistory(
	            Long applicationId , Pageable pageable) {

	        Page<LoanAssessment> assessments =
	                repo.findByLoanApplicationId(applicationId , pageable);

	        return assessments.map(assessment ->
            new LoanAssessmentHistoryResponse(
                    assessment.getId(),
                    assessment.getLoanApplication().getId(),
                    assessment.getMonthlyEmi(),
                    assessment.getExistingDti(),
                    assessment.getProjectedDti(),
                    assessment.getTotalMonthlyObligations(),
                    assessment.getRiskCategory(),
                    assessment.getEligibilityStatus(),
                    assessment.getDecisionReason(),
                    assessment.getAssessedAt()
            )
    );
	                
	    }
}
