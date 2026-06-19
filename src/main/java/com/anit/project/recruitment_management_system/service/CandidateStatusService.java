package com.anit.project.recruitment_management_system.service;


import com.anit.project.recruitment_management_system.entity.CandidateStatus;

import java.util.List;

public interface CandidateStatusService {
	CandidateStatus saveCandidateStatus(CandidateStatus candidateStatus);

	List<CandidateStatus> getAllByCandidateId(long id);

}
