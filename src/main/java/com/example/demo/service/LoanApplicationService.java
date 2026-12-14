package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.dto.LoanApplicationDto;
import com.example.demo.entity.ApplicationStatus;
import com.example.demo.entity.LoanApplication;
import com.example.demo.repository.LoanApplicationRepository;

@Service
public class LoanApplicationService {
	private final LoanApplicationRepository repo;
	
	public LoanApplicationService(LoanApplicationRepository repo) {
		this.repo = repo;
	}
	
	public LoanApplication createApplication(LoanApplicationDto loan) {
		LoanApplication l1 = new LoanApplication();
		l1.setFullName(loan.getFullName());
		l1.setEmail(loan.getEmail());
		l1.setExistingMonthlyEmi(loan.getExistingMonthlyEmi());
		l1.setMonthlyIncome(loan.getMonthlyIncome());
		l1.setTenureMonths(loan.getTenureMonths());
		l1.setEmployeetype(loan.getEmploymentType());
		l1.setRequestedLoanAmount(loan.getRequestedLoanAmount());
		
		l1.setCreatedAt(LocalDateTime.now());
		l1.setStatus(ApplicationStatus.PENDING);
		
		return repo.save(l1);
		
	}
	
	public List<LoanApplication> getApplications(){
		return repo.findAll();
	}
	
	public LoanApplication getAppById(Long id) {
		return repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND ,  "Loan application not found with ID: " + id ));
	}
	
	
}
