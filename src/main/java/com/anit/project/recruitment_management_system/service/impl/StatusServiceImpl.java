package com.anit.project.recruitment_management_system.service.impl;


import com.anit.project.recruitment_management_system.entity.Status;
import com.anit.project.recruitment_management_system.repository.StatusRepository;
import com.anit.project.recruitment_management_system.service.StatusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StatusServiceImpl implements StatusService {

	@Autowired
	StatusRepository statusRepository;

	@Override
	public Status getStatusById(int id) {
		return statusRepository.findById(id).get();
	}

	@Override
	public Status addStatus(Status status) {
		return statusRepository.save(status);
	}

	@Override
	public Status getStatusByName(String name) {
		return statusRepository.findByName(name);
	}

}
