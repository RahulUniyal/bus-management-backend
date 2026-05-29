package com.busapp.busmanagement.repository;

import com.busapp.busmanagement.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    List<Attendance> findByStudentId(Long studentId);
    List<Attendance> findByDate(LocalDate date);
    boolean existsByStudentIdAndDate(Long studentId, LocalDate date);
}