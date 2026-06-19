package com.anit.project.recruitment_management_system.dto;


import com.anit.project.recruitment_management_system.entity.Candidate;
import com.anit.project.recruitment_management_system.entity.Department;
import com.anit.project.recruitment_management_system.entity.Position;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class VacancyDto {

	private long id;
	private String requirement;
	private String responsibility;
	private String description;
	private String preference;
	private String startWorkingDay;
	private String endWorkingDay;
	private String startWorkingHour;
	private String endWorkingHour;
	private String salary;
	private int count;
	private String type;
	private boolean reopenStatus;
	private boolean reopened;
	private LocalDate createdDate;
	private LocalTime createdTime;
	private LocalDate updatedDate;
	private LocalTime updatedTime;
	private int createdUserId;
	private int updatedUserId;
	private LocalDate dueDate;
	private boolean active;
	private boolean urgent;
	private LocalDate reopenDate;
	private LocalTime reopenTime;
	private Department department;
	private List<Candidate> candidates;
	private Position position;

}