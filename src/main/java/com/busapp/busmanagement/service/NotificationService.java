package com.busapp.busmanagement.service;

import com.busapp.busmanagement.entity.Notification;
import com.busapp.busmanagement.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public Notification createNotification(String title, String message, Notification.Type type) {
        Notification notification = new Notification();
        notification.setTitle(title);
        notification.setMessage(message);
        notification.setType(type);
        notification.setCreatedAt(LocalDateTime.now());
        notification.setIsActive(true);
        return notificationRepository.save(notification);
    }

    public List<Notification> getAllNotifications() {
        return notificationRepository.findByIsActiveTrueOrderByCreatedAtDesc();
    }

    public List<Notification> getNotificationsByType(Notification.Type type) {
        return notificationRepository.findByType(type);
    }

    public void deleteNotification(Long id) {
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found!"));
        notification.setIsActive(false);
        notificationRepository.save(notification);
    }
}