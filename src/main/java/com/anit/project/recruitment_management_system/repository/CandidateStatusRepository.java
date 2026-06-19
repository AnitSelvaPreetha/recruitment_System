package com.anit.project.recruitment_management_system.repository;


import com.anit.project.recruitment_management_system.entity.CandidateStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CandidateStatusRepository extends JpaRepository<CandidateStatus, Long> {
	List<CandidateStatus> findByCandidateId(Long candidateId);
}
