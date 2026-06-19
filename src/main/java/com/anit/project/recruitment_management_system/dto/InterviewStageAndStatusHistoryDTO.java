package com.anit.project.recruitment_management_system.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class InterviewStageAndStatusHistoryDTO {

	private String interviewDate;
	private String changeStatusBy;
	private String status;
	private String interviewers;
	private String interviewStage;


}
