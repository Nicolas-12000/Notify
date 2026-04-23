package com.universidad.notificaciones.service.sender;

import com.universidad.notificaciones.model.Notification;

public interface NotificationSender<T extends Notification> {
    boolean send(T notification);
}
