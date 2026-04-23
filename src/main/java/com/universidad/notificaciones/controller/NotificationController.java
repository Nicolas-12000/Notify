package com.universidad.notificaciones.controller;

import com.universidad.notificaciones.dto.NotificationRequestDto;
import com.universidad.notificaciones.dto.NotificationResponseDto;
import com.universidad.notificaciones.service.NotificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService service;

    @PostMapping("/users")
    public ResponseEntity<com.universidad.notificaciones.model.User> createUser(@RequestBody com.universidad.notificaciones.model.User user) {
        return ResponseEntity.ok(service.createUser(user));
    }

    @PostMapping("/email")
    public ResponseEntity<NotificationResponseDto> sendEmail(@Valid @RequestBody NotificationRequestDto dto) {
        return ResponseEntity.ok(service.sendEmail(dto));
    }

    @PostMapping("/sms")
    public ResponseEntity<NotificationResponseDto> sendSms(@Valid @RequestBody NotificationRequestDto dto) {
        return ResponseEntity.ok(service.sendSms(dto));
    }

    @PostMapping("/mobile")
    public ResponseEntity<NotificationResponseDto> sendMobile(@Valid @RequestBody NotificationRequestDto dto) {
        return ResponseEntity.ok(service.sendMobile(dto));
    }

    @GetMapping
    public ResponseEntity<List<NotificationResponseDto>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<NotificationResponseDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }
}
