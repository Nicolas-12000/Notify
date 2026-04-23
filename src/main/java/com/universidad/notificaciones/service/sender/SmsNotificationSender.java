package com.universidad.notificaciones.service.sender;

import com.universidad.notificaciones.model.SmsNotification;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class SmsNotificationSender implements NotificationSender<SmsNotification> {

    @Override
    public boolean send(SmsNotification notification) {
        log.info("Sending SMS to: {} via carrier: {}", notification.getPhoneNumber(), notification.getCarrier());
        // Simulating SMS sending logic
        return true;
    }
}
