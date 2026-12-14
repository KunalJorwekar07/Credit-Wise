package com.example.demo.controller;
import com.example.demo.entity.LoanApplication;
import org.springframework.data.domain.Sort;
import com.example.demo.entity.LoanAssessment;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.assesment.CreditRiskAssessmentService;
import com.example.demo.assesment.LoanEligibilityService;
import com.example.demo.dto.LoanApplicationDto;
import com.example.demo.dto.LoanAssessmentHistoryResponse;
import com.example.demo.dto.LoanAssessmentResponse;
import com.example.demo.dto.LoanEligibilityResponse;
import com.example.demo.entity.LoanApplication;
import com.example.demo.service.LoanApplicationService;
import com.example.demo.service.LoanAssessmentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/loan")
public class LoanApplicationController {
	
	private final LoanApplicationService service;
	private final CreditRiskAssessmentService assesment;
	private final LoanEligibilityService eligibilityService;
	private final LoanAssessmentService AssessmentService;
	
	public LoanApplicationController(LoanApplicationService service , CreditRiskAssessmentService assesment , LoanEligibilityService eligibilityService ,LoanAssessmentService AssessmentService) {
		this.service = service;
		this.assesment = assesment;
		this.eligibilityService = eligibilityService;
		this.AssessmentService = AssessmentService;
	}
	
	@GetMapping
	public ResponseEntity<List<LoanApplication>> showApplication(){
		return ResponseEntity.ok(service.getApplications());
	}
	
	@PostMapping
	public ResponseEntity<LoanApplication> AddApplication(@Valid @RequestBody LoanApplicationDto app){
		LoanApplication l1 = service.createApplication(app);
		return new ResponseEntity<>(l1,HttpStatus.CREATED);
	}
	
	@GetMapping("{id}/assesment")
	public ResponseEntity<LoanAssessmentResponse> getAssesment(@PathVariable Long id){
		LoanApplication loan = service.getAppById(id);
		LoanAssessmentResponse res = assesment.assess(loan);
		
		return ResponseEntity.ok(res);
		
	}
	
	@GetMapping("/{id}/eligibility")
	public ResponseEntity<LoanEligibilityResponse> checkEligibility(
	        @PathVariable Long id) {

	    LoanApplication application =
	            service.getAppById(id);

	    LoanEligibilityResponse response =
	            eligibilityService.checkEligibility(application);

	    return ResponseEntity.ok(response);
	}
	
	
	@GetMapping("/{id}/assessments")
	public ResponseEntity<Page<LoanAssessmentHistoryResponse>>
	        getAssessmentHistory(
	                @PathVariable Long id,
	                @PageableDefault(
	                        size = 5,
	                        sort = "assessedAt",
	                        direction = Sort.Direction.DESC
	                ) Pageable pageable) {

		service.getAppById(id);

	    Page<LoanAssessmentHistoryResponse> history =
	    		AssessmentService.getAssessmentHistory(id, pageable);

	    return ResponseEntity.ok(history);
	}
}
