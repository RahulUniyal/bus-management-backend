package com.busapp.busmanagement.controller;

import com.busapp.busmanagement.entity.Notification;
import com.busapp.busmanagement.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @GetMapping
    public ResponseEntity<List<Notification>> getAllNotifications() {
        return ResponseEntity.ok(notificationService.getAllNotifications());
    }

    @PostMapping
    public ResponseEntity<Notification> createNotification(
            @RequestParam String title,
            @RequestParam String message,
            @RequestParam String type) {
        return ResponseEntity.ok(notificationService.createNotification(
                title, message, Notification.Type.valueOf(type.toUpperCase())));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteNotification(@PathVariable Long id) {
        notificationService.deleteNotification(id);
        return ResponseEntity.ok("Notification deleted!");
    }
}