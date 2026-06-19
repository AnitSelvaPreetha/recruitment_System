package com.anit.project.recruitment_management_system.service;


import com.anit.project.recruitment_management_system.entity.Notification;
import com.anit.project.recruitment_management_system.entity.User;
import com.anit.project.recruitment_management_system.entity.Vacancy;

import java.time.LocalDateTime;
import java.util.List;

public interface NotificationService {

	void createNotification(String message, LocalDateTime createdAt, Vacancy vacancy);

	void updateNotificationStatus(Notification notification, List<User> user);

	Notification getNotificationById(long id);

	List<Notification> getAllNotifications();

	List<Notification> getAllByUserId(int id);
}