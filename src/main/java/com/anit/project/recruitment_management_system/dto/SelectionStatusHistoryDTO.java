package com.anit.project.recruitment_management_system.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SelectionStatusHistoryDTO {
	private String selectionStatusChangeDate;
	private String selectionStatus;
	private String changedUserName;


}
