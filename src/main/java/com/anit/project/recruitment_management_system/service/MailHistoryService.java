package com.anit.project.recruitment_management_system.service;


import com.anit.project.recruitment_management_system.entity.MailHistory;
import org.springframework.data.jpa.datatables.mapping.DataTablesInput;
import org.springframework.data.jpa.datatables.mapping.DataTablesOutput;

import javax.validation.Valid;
import java.util.List;

public interface MailHistoryService {
	public MailHistory storeMailHistory(MailHistory mailHistory);

	public List<MailHistory> getAllMailHistory();

	DataTablesOutput<MailHistory> getDataTableData(@Valid DataTablesInput input);

}