package com.anit.project.recruitment_management_system.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ReviewViewerDTO {

	private String reviewerName;

	private String review;

	private String reviewedDateTime;



}
