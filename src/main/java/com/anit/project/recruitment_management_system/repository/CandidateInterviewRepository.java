package com.anit.project.recruitment_management_system.repository;


import com.anit.project.recruitment_management_system.entity.CandidateInterview;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CandidateInterviewRepository extends JpaRepository<CandidateInterview, Long> {
	List<CandidateInterview> findByCandidateId(long candidateId);

	List<CandidateInterview> findByCandidateIdAndInterviewStatus(Long candidateId, boolean interviewStatus);

	List<CandidateInterview> findReviewsByCandidateId(Long candidateId);
}
