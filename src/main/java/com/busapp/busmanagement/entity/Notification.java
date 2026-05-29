package com.busapp.busmanagement.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "notifications")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String message;

    @Enumerated(EnumType.STRING)
    private Type type;

    public enum Type {
        HOLIDAY, DELAY, GENERAL
    }

    private LocalDateTime createdAt;

    private Boolean isActive = true;
}