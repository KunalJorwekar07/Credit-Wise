package com.example.demo.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.LoanAssessment;

@Repository
public interface LoanAssesmentRepo extends JpaRepository<LoanAssessment, Long>{
	List<LoanAssessment> findByLoanApplicationId(Long applicationId);
	 Page<LoanAssessment> findByLoanApplicationId(
	            Long applicationId,
	            Pageable pageable
	    );
}
