package com.anit.project.recruitment_management_system.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {

	private int id;
	private String name;
	private String email;
	private String password;
	private String role;
	private boolean status;


}
