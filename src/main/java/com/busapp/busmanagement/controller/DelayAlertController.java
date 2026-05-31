package com.busapp.busmanagement.controller;

import com.busapp.busmanagement.entity.DelayAlert;
import com.busapp.busmanagement.service.DelayAlertService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/delays")
@RequiredArgsConstructor
public class DelayAlertController {

    private final DelayAlertService delayAlertService;

    @PostMapping("/{busId}")
    public ResponseEntity<DelayAlert> createAlert(
            @PathVariable Long busId,
            @RequestParam Integer delayMinutes,
            @RequestParam String reason) {
        return ResponseEntity.ok(delayAlertService.createAlert(busId, delayMinutes, reason));
    }

    @GetMapping("/active")
    public ResponseEntity<List<DelayAlert>> getActiveAlerts() {
        return ResponseEntity.ok(delayAlertService.getActiveAlerts());
    }

    @GetMapping("/bus/{busId}")
    public ResponseEntity<List<DelayAlert>> getAlertsByBus(@PathVariable Long busId) {
        return ResponseEntity.ok(delayAlertService.getAlertsByBus(busId));
    }

    @PutMapping("/resolve/{alertId}")
    public ResponseEntity<DelayAlert> resolveAlert(@PathVariable Long alertId) {
        return ResponseEntity.ok(delayAlertService.resolveAlert(alertId));
    }
}