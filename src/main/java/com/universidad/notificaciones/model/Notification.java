package com.universidad.notificaciones.model;

import com.universidad.notificaciones.enums.NotificationStatus;
import com.universidad.notificaciones.enums.NotificationType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
@Inheritance(strategy = InheritanceType.JOINED)
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public abstract class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected Long id;

    @Column(nullable = false)
    protected String code;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    protected User recipient;

    @Column(nullable = false, length = 1000)
    protected String message;

    @Column(name = "sent_date")
    protected LocalDateTime sentDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    protected NotificationStatus status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    protected NotificationType type;

    public abstract String getChannel();
}
