package com.busapp.busmanagement.repository;

import com.busapp.busmanagement.entity.Bus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BusRepository extends JpaRepository<Bus, Long> {
    List<Bus> findByIsActiveTrue();
    List<Bus> findByDriverId(Long driverId);
}