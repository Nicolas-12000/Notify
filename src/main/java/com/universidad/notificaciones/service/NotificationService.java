package com.universidad.notificaciones.service;

import com.universidad.notificaciones.dto.NotificationRequestDto;
import com.universidad.notificaciones.dto.NotificationResponseDto;
import com.universidad.notificaciones.enums.NotificationStatus;
import com.universidad.notificaciones.model.EmailNotification;
import com.universidad.notificaciones.model.MobileNotification;
import com.universidad.notificaciones.model.Notification;
import com.universidad.notificaciones.model.SmsNotification;
import com.universidad.notificaciones.repository.NotificationRepository;
import com.universidad.notificaciones.service.sender.NotificationSender;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationSender<EmailNotification> emailSender;
    private final NotificationSender<SmsNotification> smsSender;
    private final NotificationSender<MobileNotification> mobileSender;
    private final NotificationRepository repository;

    @Transactional
    public NotificationResponseDto sendEmail(NotificationRequestDto dto) {
        EmailNotification notification = EmailNotification.builder()
                .code(dto.getCode())
                .recipient(dto.getRecipient())
                .message(dto.getMessage())
                .type(dto.getType())
                .status(NotificationStatus.PENDING)
                .emailAddress(dto.getEmailAddress())
                .subject(dto.getSubject())
                .ccList(dto.getCcList())
                .build();

        notification = repository.save(notification);
        boolean success = emailSender.send(notification);
        updateStatus(notification, success);
        
        return mapToResponseDto(notification);
    }

    @Transactional
    public NotificationResponseDto sendSms(NotificationRequestDto dto) {
        SmsNotification notification = SmsNotification.builder()
                .code(dto.getCode())
                .recipient(dto.getRecipient())
                .message(dto.getMessage())
                .type(dto.getType())
                .status(NotificationStatus.PENDING)
                .phoneNumber(dto.getPhoneNumber())
                .carrier(dto.getCarrier())
                .build();

        notification = repository.save(notification);
        boolean success = smsSender.send(notification);
        updateStatus(notification, success);

        return mapToResponseDto(notification);
    }

    @Transactional
    public NotificationResponseDto sendMobile(NotificationRequestDto dto) {
        MobileNotification notification = MobileNotification.builder()
                .code(dto.getCode())
                .recipient(dto.getRecipient())
                .message(dto.getMessage())
                .type(dto.getType())
                .status(NotificationStatus.PENDING)
                .deviceToken(dto.getDeviceToken())
                .appVersion(dto.getAppVersion())
                .priority(dto.getPriority())
                .build();

        notification = repository.save(notification);
        boolean success = mobileSender.send(notification);
        updateStatus(notification, success);

        return mapToResponseDto(notification);
    }

    public List<NotificationResponseDto> findAll() {
        return repository.findAll().stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    public NotificationResponseDto findById(Long id) {
        return repository.findById(id)
                .map(this::mapToResponseDto)
                .orElseThrow(() -> new RuntimeException("Notification not found with id: " + id));
    }

    private void updateStatus(Notification notification, boolean success) {
        notification.setStatus(success ? NotificationStatus.SENT : NotificationStatus.FAILED);
        notification.setSentDate(LocalDateTime.now());
        repository.save(notification);
    }

    private NotificationResponseDto mapToResponseDto(Notification notification) {
        return NotificationResponseDto.builder()
                .id(notification.getId())
                .code(notification.getCode())
                .recipient(notification.getRecipient())
                .message(notification.getMessage())
                .sentDate(notification.getSentDate())
                .status(notification.getStatus())
                .type(notification.getType())
                .channel(notification.getChannel())
                .build();
    }
}
