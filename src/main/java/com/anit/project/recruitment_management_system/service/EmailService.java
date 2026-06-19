package com.anit.project.recruitment_management_system.service;


import com.anit.project.recruitment_management_system.entity.User;
import com.anit.project.recruitment_management_system.model.Email;
import org.springframework.messaging.MessagingException;
import org.springframework.security.core.Authentication;



public interface EmailService {

	public User getCurrentUser(Authentication authentication);

	public String sendMail(String toEmail, String subject, String body) throws MessagingException;

	public String sendMailWithCCAttachment(Email email);

	public String validateCCAndAttachment(String[] ccAddress, String[] attachment);
}