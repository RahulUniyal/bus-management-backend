package com.busapp.busmanagement.controller;

import com.busapp.busmanagement.entity.*;
import com.busapp.busmanagement.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final UserRepository userRepository;
    private final BusRepository busRepository;
    private final AttendanceRepository attendanceRepository;
    private final NotificationRepository notificationRepository;
    private final DelayAlertRepository delayAlertRepository;

    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, Object>> getDashboard() {
        Map<String, Object> dashboard = new HashMap<>();

        // Total counts
        dashboard.put("totalUsers", userRepository.count());
        dashboard.put("totalBuses", busRepository.count());
        dashboard.put("totalNotifications", notificationRepository.count());
        dashboard.put("activeDelayAlerts", delayAlertRepository.findByIsResolvedFalse().size());

        // Lists
        dashboard.put("allBuses", busRepository.findByIsActiveTrue());
        dashboard.put("recentNotifications", notificationRepository.findByIsActiveTrueOrderByCreatedAtDesc());
        dashboard.put("activeAlerts", delayAlertRepository.findByIsResolvedFalse());

        // Users by role
        List<User> allUsers = userRepository.findAll();
        long studentCount = allUsers.stream()
                .filter(u -> u.getRole() == User.Role.STUDENT)
                .count();
        long driverCount = allUsers.stream()
                .filter(u -> u.getRole() == User.Role.DRIVER)
                .count();

        dashboard.put("totalStudents", studentCount);
        dashboard.put("totalDrivers", driverCount);

        return ResponseEntity.ok(dashboard);
    }

    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userRepository.findAll());
    }

    @GetMapping("/attendance")
    public ResponseEntity<List<Attendance>> getAllAttendance() {
        return ResponseEntity.ok(attendanceRepository.findAll());
    }
}