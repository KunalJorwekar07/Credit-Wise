package com.example.demo.dto;

import com.example.demo.assesment.EligibilityStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class LoanEligibilityResponse {

    private EligibilityStatus eligibilityStatus;

    private String decisionReason;

    private LoanAssessmentResponse assessment;
}