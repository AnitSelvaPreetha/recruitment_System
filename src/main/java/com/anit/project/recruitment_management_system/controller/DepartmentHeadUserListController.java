package com.anit.project.recruitment_management_system.controller;


import com.anit.project.recruitment_management_system.entity.User;
import com.anit.project.recruitment_management_system.model.AppUserDetails;
import com.anit.project.recruitment_management_system.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.datatables.mapping.DataTablesInput;

import org.springframework.data.jpa.datatables.mapping.DataTablesOutput;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.validation.Valid;

@Controller
@RequestMapping("/department-head")
public class DepartmentHeadUserListController {
	@Autowired
	private UserService userService;

	public int getCurrentUserId() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		if (authentication != null && authentication.isAuthenticated()) {
			Object principal = authentication.getPrincipal();

			if (principal instanceof AppUserDetails) {
				AppUserDetails userDetails = (AppUserDetails) principal;
				int id = userDetails.getId();
				return id;
			}
		}

		return -1;
	}

	@GetMapping("/users")
	public String userTable() {
		return "department/department-interviewer-table";
	}

	@GetMapping("/user-data")
	@ResponseBody
	public DataTablesOutput<User> getDataTableData(@Valid DataTablesInput input) {
		User user = userService.getUserById(getCurrentUserId());
		return userService.getUsersForDepartmentHead(input, user.getDepartment().getId());
	}
}
