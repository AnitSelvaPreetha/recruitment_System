package com.anit.project.recruitment_management_system.repository;

import com.anit.project.recruitment_management_system.entity.MailHistory;
import org.springframework.data.jpa.datatables.repository.DataTablesRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface MailHistoryRepository
		extends JpaRepository<MailHistory, Long>, DataTablesRepository<MailHistory, Long> {

}