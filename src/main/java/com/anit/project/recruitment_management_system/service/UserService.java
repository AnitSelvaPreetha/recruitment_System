package com.anit.project.recruitment_management_system.service;

import com.anit.project.recruitment_management_system.entity.User;
import org.springframework.data.jpa.datatables.mapping.DataTablesInput;
import org.springframework.data.jpa.datatables.mapping.DataTablesOutput;

import javax.transaction.Transactional;
import javax.validation.Valid;
import java.util.List;

public interface UserService {
	User addUser(User user);

	User updateUser(User user);

	User getUserById(int id);

	User getUserByRole(String role);

	@Transactional
	void changeUserStatus(int id, boolean status);

	DataTablesOutput<User> getDataTableData(@Valid DataTablesInput input);

	List<User> getUserByEmail(String email);

	DataTablesOutput<User> getUsersForDepartmentHead(@Valid DataTablesInput input, int departmentId);

	List<User> getInterviewers(int departmentId);

}
