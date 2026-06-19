package com.anit.project.recruitment_management_system.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigInteger;
import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CandidateSummaryDTO {
	private BigInteger no;
	private String name;
	private LocalDate submit_date;
	private String interview_date;
	private String gender_text;
	private String department_name;
	private String position_name;

	private String dob;
	private String phone;
	private String education;
	private String email;
	private String tech_skill;
	private String language_skill;
	private String main_tech;
	private String exp;
	private String level;
	private String expected_salary;

	private String combine_status;

	private String interview_stage;
	private String candidate_special_status;



}
