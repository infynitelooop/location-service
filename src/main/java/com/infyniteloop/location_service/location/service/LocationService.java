package com.infyniteloop.location_service.location.service;

import com.infyniteloop.location_service.location.entity.Location;
import com.infyniteloop.location_service.location.repository.LocationRepository;
import exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LocationService {

    private final LocationRepository locationRepository;

    public Location findByName(String locationName) {
        return locationRepository.findByName(locationName)
                .orElseThrow(() -> new NotFoundException( " Location not found : " + locationName));
    }

    public Location save(Location location) {
        return locationRepository.save(location);
    }
}
