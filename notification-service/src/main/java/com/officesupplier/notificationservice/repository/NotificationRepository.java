package com.officesupplier.notificationservice.repository;

import com.officesupplier.notificationservice.entity.Notification;
import com.officesupplier.notificationservice.entity.NotificationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByStatus(NotificationStatus status);

}