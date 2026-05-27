package com.infyniteloop.location_service.location.controller;


import com.infyniteloop.location_service.location.entity.Division;
import com.infyniteloop.location_service.location.entity.Location;
import com.infyniteloop.location_service.location.entity.dto.request.LocationRequest;
import com.infyniteloop.location_service.location.repository.DivisionRepository;
import com.infyniteloop.location_service.location.service.LocationService;
import exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/location")
@RequiredArgsConstructor
public class LocationController {

    private final LocationService locationService;
    private final DivisionRepository divisionRepository;

    @GetMapping("/{name}")
    public Location findByName(@PathVariable String name){
        return locationService.findByName(name);
    }

    @PostMapping
    public Location save(@RequestBody LocationRequest locationRequest){

        Division division = divisionRepository.findById(java.util.UUID.fromString(locationRequest.divisionId()))
                .orElseThrow(() ->
                        new NotFoundException("Division not found"));

        Location location = new Location();
        location.setName(locationRequest.name());
        location.setDivision(division);

        return locationService.save(location);
    }
}
