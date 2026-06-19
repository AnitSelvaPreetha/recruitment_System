package com.anit.project.recruitment_management_system.service;


import com.anit.project.recruitment_management_system.dto.VacancyDto;
import com.anit.project.recruitment_management_system.dto.VacancyForInterviewDTO;
import com.anit.project.recruitment_management_system.entity.Department;
import com.anit.project.recruitment_management_system.entity.Position;
import com.anit.project.recruitment_management_system.entity.Vacancy;
import org.springframework.data.jpa.datatables.mapping.DataTablesInput;
import org.springframework.data.jpa.datatables.mapping.DataTablesOutput;

import javax.validation.Valid;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

public interface VacancyService {

	void addVacancyAndNotify(VacancyDto dto, String message);

	void editVacancyAndNotify(VacancyDto dto, String message);

	void updateVacancy(VacancyDto dto);

	List<Vacancy> getAllVacancy();

	List<Vacancy> getUrgentVacancy();

	VacancyDto getVacancyById(long id);

	LocalDateTime getCurrentDateTime();

	LocalDate getCurrentDate();

	LocalTime getCurrentTime();

	String convertToFormattedTime(String timeString);

	void markVacanciesAsInactiveAfter30Days();

	int calculateDaysLeft(LocalDate createdDate);

	List<String> trimArray(String[] array);

	Vacancy getVacancyByIdForInterview(long id);

	List<VacancyForInterviewDTO> getVacanciesForInterview();

	Vacancy getVacancyByIdWithEntity(long id);

	List<Vacancy> getAllActiveVacancy();

	DataTablesOutput<Vacancy> getVacancyByDateFilter(@Valid DataTablesInput input, LocalDate startDateFrom,
			LocalDate endDateTo);

	DataTablesOutput<Vacancy> getVacancyByStatus(@Valid DataTablesInput input, String status);

	DataTablesOutput<Vacancy> getVacancyByDateFilterAndStatus(@Valid DataTablesInput input, LocalDate startDateFrom,
			LocalDate endDateTo, String status);

	// for chart
	List<Vacancy> getVacancyByDepartmentAndPosition(Department department, Position position);

	List<VacancyForInterviewDTO> getVacanciesForInterview(LocalDate threeMonthsAgo);

	List<VacancyForInterviewDTO> getVacanciesForInterviewUpdate(LocalDate threeMonthsAgo, long vacancyId);
}