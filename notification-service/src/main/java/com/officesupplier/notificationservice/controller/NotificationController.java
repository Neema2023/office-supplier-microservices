package com.officesupplier.notificationservice.controller;

import com.officesupplier.notificationservice.dto.request.NotificationRequest;
import com.officesupplier.notificationservice.dto.response.ApiResponse;
import com.officesupplier.notificationservice.dto.response.NotificationResponse;
import com.officesupplier.notificationservice.entity.NotificationStatus;
import com.officesupplier.notificationservice.service.NotificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping
    public ResponseEntity<ApiResponse<NotificationResponse>> sendNotification(
            @Valid @RequestBody NotificationRequest request) {

        NotificationResponse response =
                notificationService.sendNotification(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        true,
                        "Notification sent successfully",
                        response
                ));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<?>> getAllNotifications() {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Notifications retrieved successfully",
                        notificationService.getAllNotifications()
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<NotificationResponse>> getNotificationById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Notification retrieved successfully",
                        notificationService.getNotificationById(id)
                )
        );
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<ApiResponse<?>> getNotificationsByStatus(
            @PathVariable NotificationStatus status) {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Notifications retrieved successfully",
                        notificationService.getNotificationsByStatus(status)
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteNotification(
            @PathVariable Long id) {

        notificationService.deleteNotification(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Notification deleted successfully",
                        null
                )
        );
    }

}