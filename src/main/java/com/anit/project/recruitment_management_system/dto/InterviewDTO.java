package com.anit.project.recruitment_management_system.dto;

import com.anit.project.recruitment_management_system.entity.User;
import com.anit.project.recruitment_management_system.entity.Vacancy;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class InterviewDTO {
	private Long id;
	private String startDate;
	private String endDate;
	private String startTime;
	private String endTime;
	private String type;
	private String location;
	private int stage;
	private boolean status;
	private int createdUserId;
	private String createdDateTime;
	private int updatedUserId;
	private String updatedDateTime;
	private int canceledUserId;
	private String canceledDateTime;
	private Vacancy vacancy;
	private List<User> users;
	private String positionName;
	private String createdUserName;
	private String updatedUserName;
	private String canceledUsername;

	public InterviewDTO(Long id, String startDate, String endDate, String startTime, String endTime, String type,
						String location, int stage, boolean status, int createdUserId, String createdDateTime, int updatedUserId,
						String updatedDateTime, int canceledUserId, String canceledDateTime, Vacancy vacancy, List<User> users) {
		super();
		this.id = id;
		this.startDate = startDate;
		this.endDate = endDate;
		this.startTime = startTime;
		this.endTime = endTime;
		this.type = type;
		this.location = location;
		this.stage = stage;
		this.status = status;
		this.createdUserId = createdUserId;
		this.createdDateTime = createdDateTime;
		this.updatedUserId = updatedUserId;
		this.updatedDateTime = updatedDateTime;
		this.canceledUserId = canceledUserId;
		this.canceledDateTime = canceledDateTime;
		this.vacancy = vacancy;
		this.users = users;
	}
}