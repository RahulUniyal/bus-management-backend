package com.busapp.busmanagement.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Data
@Entity
@Table(name = "buses")
public class Bus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String busNumber;

    private Integer capacity;

    private String routeName;

    private String startPoint;

    private String endPoint;

    private String timing;

    @Column(columnDefinition = "TEXT")
    private String stops;

    private Boolean isActive = true;

    @ManyToOne
    @JoinColumn(name = "driver_id")
    private User driver;
}