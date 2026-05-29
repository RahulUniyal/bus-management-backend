package com.busapp.busmanagement.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "routes")
public class Route {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String routeName;

    private String startPoint;

    private String endPoint;

    @Column(columnDefinition = "TEXT")
    private String stops;

    private String morningTiming;

    private String eveningTiming;

    private Boolean isActive = true;
}