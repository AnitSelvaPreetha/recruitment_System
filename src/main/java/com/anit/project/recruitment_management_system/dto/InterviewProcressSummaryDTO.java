package com.anit.project.recruitment_management_system.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.math.BigInteger;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class InterviewProcressSummaryDTO {

	private String from_date;
	private String to_date;
	private String position_name;
	private BigInteger total_received_candidate;
	private BigInteger offer_mail;
	private BigInteger accepted_mail;
	private BigDecimal passed_interview_count;
	private BigDecimal pending_interview_count;
	private BigDecimal cancel_interview_count;
	private BigDecimal reached_interview_count;
	private BigDecimal interviewed_candidate;
	private BigDecimal left_to_view;

}