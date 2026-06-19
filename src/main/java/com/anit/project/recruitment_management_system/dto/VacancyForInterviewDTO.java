package com.anit.project.recruitment_management_system.dto;


import com.anit.project.recruitment_management_system.entity.Department;
import com.anit.project.recruitment_management_system.entity.Position;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class VacancyForInterviewDTO {
	private long id;
	private Position position;
	private Department department;
	private LocalDate createdDate;
	private LocalDate dueDate;


}