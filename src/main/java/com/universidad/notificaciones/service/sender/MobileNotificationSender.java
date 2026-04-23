package com.universidad.notificaciones.service.sender;

import com.universidad.notificaciones.model.MobileNotification;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class MobileNotificationSender implements NotificationSender<MobileNotification> {

    @Override
    public boolean send(MobileNotification notification) {
        log.info("Sending Mobile Push to token: {} with priority: {}", notification.getDeviceToken(), notification.getPriority());
        // Simulating push notification logic
        return true;
    }
}
