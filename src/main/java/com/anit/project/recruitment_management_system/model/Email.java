package com.anit.project.recruitment_management_system.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class Email {
	private String recipientAddress;
	private String[] ccAddress;
	private String subject;
	private String body;
	private String[] attachment;

	public Email(String recipientAddress, String[] ccAddress, String subject, String body, String[] attachment) {
		super();
		this.recipientAddress = recipientAddress;
		this.ccAddress = ccAddress;
		this.subject = subject;
		this.body = body;
		this.attachment = attachment;
	}

}