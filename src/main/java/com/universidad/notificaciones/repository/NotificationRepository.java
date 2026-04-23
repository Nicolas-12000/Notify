package com.universidad.notificaciones.repository;

import com.universidad.notificaciones.model.Notification;
import com.universidad.notificaciones.enums.NotificationStatus;
import com.universidad.notificaciones.enums.NotificationType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByStatus(NotificationStatus status);
    List<Notification> findByType(NotificationType type);
    List<Notification> findByRecipient(String recipient);
}
