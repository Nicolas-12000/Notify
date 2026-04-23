package com.universidad.notificaciones.dto;

import com.universidad.notificaciones.enums.NotificationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationRequestDto {

    @NotBlank(message = "Code is required")
    private String code;

    @NotBlank(message = "Recipient is required")
    private String recipient;

    @NotBlank(message = "Message is required")
    private String message;

    @NotNull(message = "Type is required")
    private NotificationType type;

    // Email specific
    private String emailAddress;
    private String subject;
    private String ccList;

    // SMS specific
    private String phoneNumber;
    private String carrier;

    // Mobile specific
    private String deviceToken;
    private String appVersion;
    private String priority;
}
