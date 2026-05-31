package com.busapp.busmanagement.service;

import com.busapp.busmanagement.entity.Bus;
import com.busapp.busmanagement.repository.BusRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BusService {

    private final BusRepository busRepository;

    public List<Bus> getAllBuses() {
        return busRepository.findByIsActiveTrue();
    }

    public Bus getBusById(Long id) {
        return busRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bus not found!"));
    }

    public Bus addBus(Bus bus) {
        return busRepository.save(bus);
    }

    public Bus updateBus(Long id, Bus busDetails) {
        Bus bus = getBusById(id);
        bus.setBusNumber(busDetails.getBusNumber());
        bus.setCapacity(busDetails.getCapacity());
        bus.setRouteName(busDetails.getRouteName());
        bus.setStartPoint(busDetails.getStartPoint());
        bus.setEndPoint(busDetails.getEndPoint());
        bus.setTiming(busDetails.getTiming());
        bus.setStops(busDetails.getStops());
        return busRepository.save(bus);
    }

    public void deleteBus(Long id) {
        Bus bus = getBusById(id);
        bus.setIsActive(false);
        busRepository.save(bus);
    }
}