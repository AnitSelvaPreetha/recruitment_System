package com.anit.project.recruitment_management_system.service;


import com.anit.project.recruitment_management_system.entity.Department;
import org.springframework.data.jpa.datatables.mapping.DataTablesInput;
import org.springframework.data.jpa.datatables.mapping.DataTablesOutput;

import javax.validation.Valid;
import java.util.List;

public interface DepartmentService {
	public int getCurrentUserId();

	Department addDepartment(Department department);

	Department updateDepartment(Department department);

	Department getDepartmentById(int id);

	Department checkDepartmentDuplicate(String name);

	Department checkDepartmentDuplicateForUpdate(String name, int id);

	List<Department> getDepartments();

	DataTablesOutput<Department> getDataTableData(@Valid DataTablesInput input);

}