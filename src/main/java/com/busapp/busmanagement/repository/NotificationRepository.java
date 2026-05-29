package com.busapp.busmanagement.repository;

import com.busapp.busmanagement.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByIsActiveTrueOrderByCreatedAtDesc();
    List<Notification> findByType(Notification.Type type);
}