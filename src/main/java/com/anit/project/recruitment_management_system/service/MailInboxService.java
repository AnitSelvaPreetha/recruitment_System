package com.anit.project.recruitment_management_system.service;


import com.anit.project.recruitment_management_system.model.EmailInbox;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;

import java.io.IOException;
import java.util.List;

public interface MailInboxService {
	public int getAttachmentCount(Message message) throws MessagingException, IOException;

	public List<EmailInbox> readEmailsLast24Hours() throws MessagingException;

	public String getEmailContent(Message message) throws MessagingException, IOException;
}
