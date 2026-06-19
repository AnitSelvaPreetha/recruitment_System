package com.anit.project.recruitment_management_system.service.impl;

import com.anit.project.recruitment_management_system.model.EmailInbox;
import com.anit.project.recruitment_management_system.service.MailInboxService;
import jakarta.mail.*;
import jakarta.mail.search.ComparisonTerm;
import jakarta.mail.search.ReceivedDateTerm;
import jakarta.mail.search.SearchTerm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.*;

@Service
public class MailInboxServiceImpl implements MailInboxService {

	@Value("${mail.imap.host}")
	private String imapHost;

	@Value("${mail.username}")
	private String username;

	@Value("${mail.password}")
	private String password;

	@Override
	public int getAttachmentCount(Message message)
			throws MessagingException, IOException {

		int attachmentCount = 0;
		Object content = message.getContent();

		if (content instanceof Multipart multipart) {
			for (int i = 0; i < multipart.getCount(); i++) {
				BodyPart bodyPart = multipart.getBodyPart(i);

				if (Part.ATTACHMENT.equalsIgnoreCase(bodyPart.getDisposition())) {
					attachmentCount++;
				}
			}
		}

		return attachmentCount;
	}

	@Override
	public List<EmailInbox> readEmailsLast24Hours() throws MessagingException {

		Properties properties = new Properties();
		properties.put("mail.store.protocol", "imaps");

		Session session = Session.getInstance(properties);

		Store store = session.getStore("imaps");
		store.connect(imapHost, username, password);

		Folder inbox = store.getFolder("INBOX");
		inbox.open(Folder.READ_ONLY);

		long currentTimeMillis = System.currentTimeMillis();
		long twentyFourHoursAgo = currentTimeMillis - (24 * 60 * 60 * 1000);

		Date sinceDate = new Date(twentyFourHoursAgo);

		SearchTerm searchTerm =
				new ReceivedDateTerm(ComparisonTerm.GE, sinceDate);

		Message[] messages = inbox.search(searchTerm);

		Arrays.sort(messages, (msg1, msg2) -> {
			try {
				return msg2.getSentDate().compareTo(msg1.getSentDate());
			} catch (MessagingException e) {
				return 0;
			}
		});

		List<EmailInbox> emailInfoList = new ArrayList<>();

		for (Message message : messages) {
			try {

				String subject = message.getSubject();

				Address[] fromAddresses = message.getFrom();

				String sender = "";

				if (fromAddresses != null && fromAddresses.length > 0) {
					sender = fromAddresses[0].toString();
				}

				String emailContent = getEmailContent(message);

				int maxPreviewLength = 150;

				String emailPreview =
						emailContent.substring(
								0,
								Math.min(emailContent.length(), maxPreviewLength)
						);

				int attachmentCount = getAttachmentCount(message);

				Date sentDate = message.getSentDate();

				SimpleDateFormat dateFormat =
						new SimpleDateFormat("E MMM dd yyyy HH:mm:ss");

				String formattedSentDate =
						dateFormat.format(sentDate);

				EmailInbox emailInfo = new EmailInbox();

				emailInfo.setSentDate(formattedSentDate);
				emailInfo.setSender(sender);
				emailInfo.setSubject(subject);
				emailInfo.setBody(emailContent);
				emailInfo.setAttachmentCount(attachmentCount);
				emailInfo.setBodyPreview(emailPreview + "...");

				emailInfoList.add(emailInfo);

			} catch (MessagingException | IOException e) {
				e.printStackTrace();
			}
		}

		inbox.close(false);
		store.close();

		return emailInfoList;
	}

	@Override
	public String getEmailContent(Message message)
			throws MessagingException, IOException {

		Object content = message.getContent();

		if (content instanceof Multipart multipart) {

			StringBuilder plainTextContent = new StringBuilder();
			StringBuilder htmlContent = new StringBuilder();

			Set<String> processedContent = new HashSet<>();

			for (int i = 0; i < multipart.getCount(); i++) {

				BodyPart bodyPart = multipart.getBodyPart(i);

				if (bodyPart.isMimeType("text/plain")) {

					String plainText = bodyPart.getContent().toString();

					if (!processedContent.contains(plainText)) {
						plainTextContent.append(plainText);
						processedContent.add(plainText);
					}

				} else if (bodyPart.isMimeType("text/html")) {

					String html = bodyPart.getContent().toString();

					if (!processedContent.contains(html)) {
						htmlContent.append(html);
						processedContent.add(html);
					}
				}
			}

			return htmlContent.length() > 0
					? htmlContent.toString()
					: plainTextContent.toString();
		}

		if (content instanceof String) {
			return (String) content;
		}

		return "Unsupported email content type";
	}
}