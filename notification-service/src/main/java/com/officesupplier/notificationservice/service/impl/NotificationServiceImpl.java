package com.officesupplier.notificationservice.service.impl;

import com.officesupplier.notificationservice.dto.request.NotificationRequest;
import com.officesupplier.notificationservice.dto.response.NotificationResponse;
import com.officesupplier.notificationservice.entity.Notification;
import com.officesupplier.notificationservice.entity.NotificationStatus;
import com.officesupplier.notificationservice.exception.NotificationNotFoundException;
import com.officesupplier.notificationservice.repository.NotificationRepository;
import com.officesupplier.notificationservice.service.NotificationService;
import com.officesupplier.notificationservice.util.AppConstants;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;

    @Override
    public NotificationResponse sendNotification(NotificationRequest request) {

        // Later this is where Email/SMS sending logic will be added.
        // For now we only save the notification.

        Notification notification = Notification.builder()
                .recipient(request.getRecipient())
                .subject(request.getSubject())
                .message(request.getMessage())
                .type(request.getType())
                .status(NotificationStatus.SENT)
                .sentAt(LocalDateTime.now())
                .build();

        Notification saved = notificationRepository.save(notification);

        return mapToResponse(saved);
    }

    @Override
    public List<NotificationResponse> getAllNotifications() {

        return notificationRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public NotificationResponse getNotificationById(Long id) {

        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() ->
                        new NotificationNotFoundException(
                                AppConstants.NOTIFICATION_NOT_FOUND
                        ));

        return mapToResponse(notification);
    }

    @Override
    public List<NotificationResponse> getNotificationsByStatus(NotificationStatus status) {

        return notificationRepository.findByStatus(status)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public void deleteNotification(Long id) {

        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() ->
                        new NotificationNotFoundException(
                                AppConstants.NOTIFICATION_NOT_FOUND
                        ));

        notificationRepository.delete(notification);
    }

    private NotificationResponse mapToResponse(Notification notification) {

        return NotificationResponse.builder()
                .id(notification.getId())
                .recipient(notification.getRecipient())
                .subject(notification.getSubject())
                .message(notification.getMessage())
                .type(notification.getType())
                .status(notification.getStatus())
                .sentAt(notification.getSentAt())
                .build();
    }

}