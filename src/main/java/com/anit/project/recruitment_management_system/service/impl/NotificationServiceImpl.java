package com.anit.project.recruitment_management_system.service.impl;


import com.anit.project.recruitment_management_system.entity.Notification;
import com.anit.project.recruitment_management_system.entity.User;
import com.anit.project.recruitment_management_system.entity.Vacancy;
import com.anit.project.recruitment_management_system.repository.NotificationRepository;
import com.anit.project.recruitment_management_system.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationServiceImpl implements NotificationService {

	@Autowired
	private NotificationRepository notificationRepository;

	@Autowired
	private SimpMessagingTemplate messagingTemplate;

	@Override
	public void createNotification(String message, LocalDateTime createdAt, Vacancy vacancy) {
		Notification notification = new Notification();
		notification.setMessage(message);
		notification.setCreatedAt(createdAt);
		notification.setStatus(false);
		notification.setVacancy(vacancy);
		notificationRepository.save(notification);
		messagingTemplate.convertAndSend("/topic/notification", message);
	}

	@Override
	public List<Notification> getAllNotifications() {
		List<Notification> list = notificationRepository.findAll();
		return list;
	}

	@Override
	public void updateNotificationStatus(Notification notification, List<User> user) {
		List<User> users = notification.getUser();
		users.addAll(user);
		notificationRepository.save(notification);
	}

	@Override
	public Notification getNotificationById(long id) {
		return notificationRepository.findById(id);
	}

	@Override
	public List<Notification> getAllByUserId(int id) {
		return notificationRepository.findAllByUserId(id);
	}

}