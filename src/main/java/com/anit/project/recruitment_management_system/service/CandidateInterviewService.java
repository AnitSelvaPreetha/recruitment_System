package com.anit.project.recruitment_management_system.service;

import com.anit.project.recruitment_management_system.entity.CandidateInterview;

import java.util.List;

public interface CandidateInterviewService {
	CandidateInterview saveCandidateInterview(CandidateInterview candidateInterview);

	List<CandidateInterview> getCandidateInterviewById(long candidateId);

	List<CandidateInterview> getCandidateInterviewByIdAndInterviewStatus(long candidateId, boolean status);

	List<CandidateInterview> getAll();

	List<CandidateInterview> getAllReviewsByCandidateId(long candidateId);
}
