package com.anit.project.recruitment_management_system.service;

import com.anit.project.recruitment_management_system.entity.PasswordReset;
import com.anit.project.recruitment_management_system.entity.User;

import java.util.List;

public interface PasswordResetService {
	public List<PasswordReset> getByUser(User user);

	public PasswordReset storePasswordReset(PasswordReset passwordReset);

	public PasswordReset updatePasswordReset(PasswordReset passwordReset);

	public PasswordReset getByResetToken(String resetToken);

	public PasswordReset getById(long id);

	public List<PasswordReset> getPasswordResetByNotNullTokens();

}