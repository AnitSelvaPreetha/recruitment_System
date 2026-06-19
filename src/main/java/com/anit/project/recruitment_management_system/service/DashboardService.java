package com.anit.project.recruitment_management_system.service;


import com.anit.project.recruitment_management_system.dto.DashboardCountDTO;

public interface DashboardService {

	// get min year of vacancy
	public int getMinYear();

	public DashboardCountDTO getDashboardCounts(int year);

	public DashboardCountDTO getDashboardCountsForDepartment(int year, int department);

}