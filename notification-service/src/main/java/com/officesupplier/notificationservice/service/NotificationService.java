package com.officesupplier.notificationservice.service;

import com.officesupplier.notificationservice.dto.request.NotificationRequest;
import com.officesupplier.notificationservice.dto.response.NotificationResponse;
import com.officesupplier.notificationservice.entity.NotificationStatus;

import java.util.List;

public interface NotificationService {

    NotificationResponse sendNotification(NotificationRequest request);

    List<NotificationResponse> getAllNotifications();

    NotificationResponse getNotificationById(Long id);

    List<NotificationResponse> getNotificationsByStatus(NotificationStatus status);

    void deleteNotification(Long id);

}