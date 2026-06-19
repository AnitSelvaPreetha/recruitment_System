package com.anit.project.recruitment_management_system.service.impl;


import com.anit.project.recruitment_management_system.entity.CandidateInterview;
import com.anit.project.recruitment_management_system.repository.CandidateInterviewRepository;
import com.anit.project.recruitment_management_system.service.CandidateInterviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CandidateInterviewServiceImpl implements CandidateInterviewService {

	@Autowired
	CandidateInterviewRepository candidateInterviewRepository;

	@Override
	public CandidateInterview saveCandidateInterview(CandidateInterview candidateInterview) {
		return candidateInterviewRepository.save(candidateInterview);
	}

	public List<CandidateInterview> getCandidateInterviewById(long candidateId) {
		return candidateInterviewRepository.findByCandidateId(candidateId);
	}

	@Override
	public List<CandidateInterview> getAll() {
		return candidateInterviewRepository.findAll();
	}

	@Override
	public List<CandidateInterview> getCandidateInterviewByIdAndInterviewStatus(long candidateId, boolean status) {
		return candidateInterviewRepository.findByCandidateIdAndInterviewStatus(candidateId, status);
	}

	@Override
	public List<CandidateInterview> getAllReviewsByCandidateId(long candidateId) {
		return candidateInterviewRepository.findReviewsByCandidateId(candidateId);
	}

}
