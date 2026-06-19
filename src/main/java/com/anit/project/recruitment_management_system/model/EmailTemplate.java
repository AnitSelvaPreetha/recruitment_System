package com.anit.project.recruitment_management_system.model;

import lombok.Getter;
import lombok.Setter;

import javax.xml.bind.annotation.XmlRootElement;

//for each email template
@XmlRootElement(name = "template")
@Getter
@Setter
public class EmailTemplate {

	private String id;

	private String subject;

	private String body;


}