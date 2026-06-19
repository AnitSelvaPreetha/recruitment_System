package com.anit.project.recruitment_management_system.service.impl;

import com.anit.project.recruitment_management_system.entity.Reviews;
import com.anit.project.recruitment_management_system.repository.ReviewRepository;
import com.anit.project.recruitment_management_system.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReviewServiceImpl implements ReviewService {

	@Autowired
	ReviewRepository reviewRepository;

	@Override
	public Reviews saveReview(Reviews reviews) {
		return reviewRepository.save(reviews);
	}

}
