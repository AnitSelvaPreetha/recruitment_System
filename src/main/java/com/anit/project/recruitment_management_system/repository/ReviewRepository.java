package com.anit.project.recruitment_management_system.repository;


import com.anit.project.recruitment_management_system.entity.Reviews;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReviewRepository extends JpaRepository<Reviews, Long> {

}
