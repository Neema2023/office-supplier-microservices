package com.officesupplier.notificationservice.dto.response;

import com.officesupplier.notificationservice.entity.NotificationStatus;
import com.officesupplier.notificationservice.entity.NotificationType;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationResponse {

    private Long id;

    private String recipient;

    private String subject;

    private String message;

    private NotificationType type;

    private NotificationStatus status;

    private LocalDateTime sentAt;

}