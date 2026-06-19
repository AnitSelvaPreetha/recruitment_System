package com.anit.project.recruitment_management_system.repository;


import com.anit.project.recruitment_management_system.entity.PasswordReset;
import com.anit.project.recruitment_management_system.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PasswordResetRepository extends JpaRepository<PasswordReset, Long> {
	List<PasswordReset> findByUser(User user);

	PasswordReset findByResetToken(String resetToken);

	@Query("SELECT ps FROM PasswordReset ps WHERE resetToken IS NOT NULL")
	List<PasswordReset> findNotNullTokens();
}