package com.anit.project.recruitment_management_system.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PositionDTO {
	private int id;
	private String name;
	private String createdDateTime;
	private String updatedDateTime;
	private int createdUserId;
	private int updatedUserId;


}
