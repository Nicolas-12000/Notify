package com.universidad.notificaciones.service.sender;

import com.universidad.notificaciones.model.EmailNotification;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class EmailNotificationSender implements NotificationSender<EmailNotification> {

    @Override
    public boolean send(EmailNotification notification) {
        log.info("Sending Email to: {} with subject: {}", notification.getEmailAddress(), notification.getSubject());
        // Simulating email sending logic
        return true;
    }
}
