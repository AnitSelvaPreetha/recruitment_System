package com.anit.project.recruitment_management_system.model;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import java.util.List;

//for all email templates
@XmlRootElement(name = "emailTemplates")
public class EmailTemplates {

	private List<EmailTemplate> templates;

	@XmlElement(name = "template")
	public List<EmailTemplate> getTemplates() {
		return templates;
	}

	public void setTemplates(List<EmailTemplate> templates) {
		this.templates = templates;
	}

}