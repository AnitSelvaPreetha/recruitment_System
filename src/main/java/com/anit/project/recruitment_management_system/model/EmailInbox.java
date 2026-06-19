package com.anit.project.recruitment_management_system.model;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class EmailInbox {
	private String sentDate;
	private String sender;
	private String subject;
	private int attachmentCount;
	private String bodyPreview;
	private String body;


}
