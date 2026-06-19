package com.anit.project.recruitment_management_system.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DashboardCountDTO {
	private long vacancyCount;
	private int activeVacancyCount;
	private int urgentVacancyCount;
	private long candidateCount;
	private long employedCandidateCount;



}