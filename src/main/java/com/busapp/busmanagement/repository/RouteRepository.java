package com.busapp.busmanagement.repository;

import com.busapp.busmanagement.entity.Route;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RouteRepository extends JpaRepository<Route, Long> {
    List<Route> findByIsActiveTrue();
}