package com.anit.project.recruitment_management_system.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentDTO {
	private int id;
	private String name;
	private String address;
	private int createdUserId;
	private String createdDateTime;
	private int updatedUserId;
	private String updatedDateTime;
	private String createdUsername;
	private String updatedUsername;

	public DepartmentDTO(int id, String name, String address, int createdUserId, String createdDateTime,
						 int updatedUserId, String updatedDateTime) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
		this.createdUserId = createdUserId;
		this.createdDateTime = createdDateTime;
		this.updatedUserId = updatedUserId;
		this.updatedDateTime = updatedDateTime;
	}
}