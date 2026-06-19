package com.anit.project.recruitment_management_system.service;


import com.anit.project.recruitment_management_system.entity.Interview;
import org.springframework.data.jpa.datatables.mapping.DataTablesInput;
import org.springframework.data.jpa.datatables.mapping.DataTablesOutput;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import javax.validation.Valid;
import java.time.LocalDate;
import java.util.List;

@Service
public interface InterviewService {

	public int getCurrentUserId(Authentication authentication);

	Interview addInterview(Interview interview);

	Interview updateInterview(Interview interview);

	List<Interview> getAllInterviews();

	Interview getInterviewById(Long id);

	DataTablesOutput<Interview> getDataTableData(@Valid DataTablesInput input);

	DataTablesOutput<Interview> getDataTableDataDate(DataTablesInput input, LocalDate startDate, LocalDate endDate);

	List<Interview> getInterviewByTypeStageVacancyIdStatus(String type, int stage, long vacancyId, boolean status);

	List<Interview> getInterviewByTypeAndStageAndStatus(String type, int stage, boolean status);

	List<Interview> getInterviewByTypeAndStageAndStatusAndVacancyId(String type, int stage, boolean status,
			long vacancyId);

	public List<Interview> checkInterviewForExpired();

	public List<Interview> getInterviewForDuplication(String type, int stage, long vacancyId);

	public List<Interview> getInterviewForDuplicationUpdate(String type, int stage, long vacancyId, long interviewId);

}