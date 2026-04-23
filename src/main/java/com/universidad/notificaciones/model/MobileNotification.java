package com.universidad.notificaciones.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "mobile_notifications")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class MobileNotification extends Notification {

    @Column(name = "device_token", nullable = false)
    private String deviceToken;

    @Column(name = "app_version")
    private String appVersion;

    @Column(nullable = false)
    private String priority;

    @Override
    public String getChannel() {
        return "MOBILE";
    }
}
