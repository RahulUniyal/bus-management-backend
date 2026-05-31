package com.busapp.busmanagement.service;

import com.busapp.busmanagement.entity.Attendance;
import com.busapp.busmanagement.entity.Bus;
import com.busapp.busmanagement.entity.User;
import com.busapp.busmanagement.repository.AttendanceRepository;
import com.busapp.busmanagement.repository.BusRepository;
import com.busapp.busmanagement.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final UserRepository userRepository;
    private final BusRepository busRepository;

    public Attendance markAbsent(Long studentId, Long busId) {
        if (attendanceRepository.existsByStudentIdAndDate(studentId, LocalDate.now())) {
            throw new RuntimeException("Attendance already marked for today!");
        }

        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found!"));

        Bus bus = busRepository.findById(busId)
                .orElseThrow(() -> new RuntimeException("Bus not found!"));

        Attendance attendance = new Attendance();
        attendance.setStudent(student);
        attendance.setBus(bus);
        attendance.setDate(LocalDate.now());
        attendance.setStatus(Attendance.Status.ABSENT);
        attendance.setMarkedAt(LocalDateTime.now().toString());

        return attendanceRepository.save(attendance);
    }

    public List<Attendance> getAttendanceByStudent(Long studentId) {
        return attendanceRepository.findByStudentId(studentId);
    }

    public List<Attendance> getAttendanceByDate(LocalDate date) {
        return attendanceRepository.findByDate(date);
    }
}