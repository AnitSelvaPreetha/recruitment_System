package com.anit.project.recruitment_management_system.service.impl;


import com.anit.project.recruitment_management_system.entity.PasswordReset;
import com.anit.project.recruitment_management_system.entity.User;
import com.anit.project.recruitment_management_system.repository.PasswordResetRepository;
import com.anit.project.recruitment_management_system.service.PasswordResetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PasswordResetServiceImpl implements PasswordResetService {
	@Autowired
	PasswordResetRepository passwordResetRepository;

	@Override
	public List<PasswordReset> getByUser(User user) {
		return passwordResetRepository.findByUser(user);
	}

	@Override
	public PasswordReset storePasswordReset(PasswordReset passwordReset) {
		return passwordResetRepository.save(passwordReset);
	}

	@Override
	public PasswordReset getByResetToken(String resetToken) {
		return passwordResetRepository.findByResetToken(resetToken);
	}

	@Override
	public PasswordReset getById(long id) {
		return passwordResetRepository.findById(id).get();
	}

	@Override
	public PasswordReset updatePasswordReset(PasswordReset passwordReset) {
		return passwordResetRepository.save(passwordReset);
	}

	@Override
	public List<PasswordReset> getPasswordResetByNotNullTokens() {
		return passwordResetRepository.findNotNullTokens();
	}

}