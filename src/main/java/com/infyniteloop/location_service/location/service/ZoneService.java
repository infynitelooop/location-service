package com.infyniteloop.location_service.location.service;


import com.infyniteloop.location_service.location.entity.Zone;
import com.infyniteloop.location_service.location.repository.ZoneRepository;
import exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ZoneService {

    private final ZoneRepository zoneRepository;

    public Zone findByName(String name) {
        return zoneRepository.findByName(name)
                .orElseThrow(() -> new NotFoundException("Zone not found"));
    }

    public List<Zone> getAllZones() {
        return zoneRepository.findAll();
    }

    public Zone save(Zone zone) {
        return zoneRepository.save(zone);
    }
}
