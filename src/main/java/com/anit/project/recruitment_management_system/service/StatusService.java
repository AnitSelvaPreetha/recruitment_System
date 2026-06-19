package com.anit.project.recruitment_management_system.service;


import com.anit.project.recruitment_management_system.entity.Status;

public interface StatusService {
	Status getStatusById(int id);

	Status addStatus(Status status);

	Status getStatusByName(String name);
}
