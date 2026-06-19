package com.anit.project.recruitment_management_system.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmailPreparationData {
	private long candidate_id;
	private long interview_id;
	private String templateId, recipientAddress, subject, body, appointmentDate, appointmentDay, appointmentStartTime,
			appointmentEndTime, zoomMeetingUrl, zoomMeetingId, zoomMeetingPasscode, joinedStartDate;
	private String[] ccAddress, attachment;
	private String basicPay, projectAllowance, mealTransportAllowanceDay, mealTransportAllowanceMonth, earnLeave,
			casualLeave, medicalLeave;





}