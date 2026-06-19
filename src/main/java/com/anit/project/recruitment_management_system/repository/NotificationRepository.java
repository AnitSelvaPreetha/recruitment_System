package com.anit.project.recruitment_management_system.repository;


import com.anit.project.recruitment_management_system.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

	List<Notification> findAllByStatus(boolean status);

	List<Notification> findAllByUserId(int id);

	Notification findById(long id);

}