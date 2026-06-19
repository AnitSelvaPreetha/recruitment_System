package com.anit.project.recruitment_management_system.service.impl;


import com.anit.project.recruitment_management_system.entity.CandidateStatus;
import com.anit.project.recruitment_management_system.repository.CandidateStatusRepository;
import com.anit.project.recruitment_management_system.service.CandidateStatusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CandidateStatusServiceImpl implements CandidateStatusService {

	@Autowired
	CandidateStatusRepository candidateStatusRepository;

	@Override
	public CandidateStatus saveCandidateStatus(CandidateStatus candidateStatus) {
		return candidateStatusRepository.save(candidateStatus);
	}

	@Override
	public List<CandidateStatus> getAllByCandidateId(long id) {
		return candidateStatusRepository.findByCandidateId(id);
	}

}
