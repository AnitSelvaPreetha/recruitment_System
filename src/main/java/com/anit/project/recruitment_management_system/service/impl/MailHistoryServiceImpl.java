package com.anit.project.recruitment_management_system.service.impl;


import com.anit.project.recruitment_management_system.entity.MailHistory;
import com.anit.project.recruitment_management_system.repository.MailHistoryRepository;
import com.anit.project.recruitment_management_system.service.MailHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.datatables.mapping.DataTablesInput;
import org.springframework.data.jpa.datatables.mapping.DataTablesOutput;
import org.springframework.stereotype.Service;

import javax.validation.Valid;
import java.util.List;

@Service
public class MailHistoryServiceImpl implements MailHistoryService {
	@Autowired
	MailHistoryRepository mailHistoryRepository;

	@Override
	public MailHistory storeMailHistory(MailHistory mailHistory) {
		return mailHistoryRepository.save(mailHistory);
	}

	@Override
	public List<MailHistory> getAllMailHistory() {
		return mailHistoryRepository.findAll();
	}

	@Override
	public DataTablesOutput<MailHistory> getDataTableData(@Valid DataTablesInput input) {
		return mailHistoryRepository.findAll(input);
	}

}