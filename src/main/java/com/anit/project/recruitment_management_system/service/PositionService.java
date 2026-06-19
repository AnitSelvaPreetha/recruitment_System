package com.anit.project.recruitment_management_system.service;


import com.anit.project.recruitment_management_system.entity.Position;
import org.springframework.data.jpa.datatables.mapping.DataTablesInput;
import org.springframework.data.jpa.datatables.mapping.DataTablesOutput;
import org.springframework.security.core.Authentication;

import java.util.List;

public interface PositionService {
	public int getCurrentUserId(Authentication authentication);

	Position addPosition(Position position);

	Position getPositionById(int id);

	List<Position> getPositionByName(String name);

	Position updatePosition(Position position);

	DataTablesOutput<Position> getDataTableData(DataTablesInput input);

	List<Position> getAllPositions();

}