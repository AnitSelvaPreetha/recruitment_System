package com.anit.project.recruitment_management_system.dto;



import com.anit.project.recruitment_management_system.entity.User;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UserSearchResponseDTO {
	private List<User> content;
	private List<Integer> pageNumbers;


}
