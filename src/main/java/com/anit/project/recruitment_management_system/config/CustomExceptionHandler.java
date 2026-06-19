package com.anit.project.recruitment_management_system.config;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

import jakarta.mail.MessagingException;

@ControllerAdvice
public class CustomExceptionHandler {

	@ExceptionHandler(MessagingException.class)
	public ModelAndView handleMessagingException(MessagingException ex) {
		return new ModelAndView("connection-timeout-exception");
	}
}