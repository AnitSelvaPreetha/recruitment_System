package com.anit.project.recruitment_management_system.service.impl;


import com.anit.project.recruitment_management_system.entity.Position;
import com.anit.project.recruitment_management_system.model.AppUserDetails;
import com.anit.project.recruitment_management_system.repository.PositionRepository;
import com.anit.project.recruitment_management_system.service.PositionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.datatables.mapping.DataTablesInput;
import org.springframework.data.jpa.datatables.mapping.DataTablesOutput;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PositionServiceImpl implements PositionService {

	@Autowired
	PositionRepository positionRepository;

	@Override
	public int getCurrentUserId(Authentication authentication) {
		AppUserDetails appUserDetails = (AppUserDetails) authentication.getPrincipal();
		return appUserDetails.getId();
	}

	@Override
	public Position addPosition(Position position) {
		return positionRepository.save(position);
	}

	@Override
	public Position getPositionById(int id) {
		return positionRepository.findById(id).get();
	}

	@Override
	public List<Position> getPositionByName(String name) {
		return positionRepository.findByName(name);
	}

	@Override
	public Position updatePosition(Position position) {
		return positionRepository.save(position);
	}

	@Override
	public DataTablesOutput<Position> getDataTableData(DataTablesInput input) {
		return positionRepository.findAll(input);
	}

	@Override
	public List<Position> getAllPositions() {
		return positionRepository.findAll();
	}

}
