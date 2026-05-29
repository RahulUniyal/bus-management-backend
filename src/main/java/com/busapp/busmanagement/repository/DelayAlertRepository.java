package com.busapp.busmanagement.repository;

import com.busapp.busmanagement.entity.DelayAlert;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DelayAlertRepository extends JpaRepository<DelayAlert, Long> {
    List<DelayAlert> findByBusId(Long busId);
    List<DelayAlert> findByIsResolvedFalse();
}