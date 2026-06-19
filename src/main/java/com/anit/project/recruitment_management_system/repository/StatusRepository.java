package com.anit.project.recruitment_management_system.repository;


import com.anit.project.recruitment_management_system.entity.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StatusRepository extends JpaRepository<Status, Integer> {
	Status findByName(String name);
}
