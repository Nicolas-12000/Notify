package com.universidad.notificaciones.dto;

import com.universidad.notificaciones.enums.NotificationStatus;
import com.universidad.notificaciones.enums.NotificationType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationResponseDto {
    private Long id;
    private String code;
    private String recipientName;
    private String recipientRole;
    private String message;
    private LocalDateTime sentDate;
    private NotificationStatus status;
    private NotificationType type;
    private String channel;
}
