package com.busapp.busmanagement.service;

import com.busapp.busmanagement.entity.Bus;
import com.busapp.busmanagement.entity.DelayAlert;
import com.busapp.busmanagement.repository.BusRepository;
import com.busapp.busmanagement.repository.DelayAlertRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DelayAlertService {

    private final DelayAlertRepository delayAlertRepository;
    private final BusRepository busRepository;

    public DelayAlert createAlert(Long busId, Integer delayMinutes, String reason) {
        Bus bus = busRepository.findById(busId)
                .orElseThrow(() -> new RuntimeException("Bus not found!"));

        DelayAlert alert = new DelayAlert();
        alert.setBus(bus);
        alert.setDelayMinutes(delayMinutes);
        alert.setReason(reason);
        alert.setTimestamp(LocalDateTime.now());
        alert.setIsResolved(false);

        return delayAlertRepository.save(alert);
    }

    public List<DelayAlert> getActiveAlerts() {
        return delayAlertRepository.findByIsResolvedFalse();
    }

    public List<DelayAlert> getAlertsByBus(Long busId) {
        return delayAlertRepository.findByBusId(busId);
    }

    public DelayAlert resolveAlert(Long alertId) {
        DelayAlert alert = delayAlertRepository.findById(alertId)
                .orElseThrow(() -> new RuntimeException("Alert not found!"));
        alert.setIsResolved(true);
        return delayAlertRepository.save(alert);
    }
}