package com.infyniteloop.location_service.location.controller;


import com.infyniteloop.location_service.location.entity.Division;
import com.infyniteloop.location_service.location.entity.Zone;
import com.infyniteloop.location_service.location.entity.dto.request.DivisionRequest;
import com.infyniteloop.location_service.location.repository.ZoneRepository;
import com.infyniteloop.location_service.location.service.DivisionService;
import exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

import static org.hibernate.type.SqlTypes.UUID;

@RestController
@RequestMapping("/division")
@RequiredArgsConstructor
public class DivisionController {

    private final DivisionService divisionService;
    private final ZoneRepository zoneRepository;

    @GetMapping("/{name}")
    public Division findByName(@PathVariable String name){
        return divisionService.findByName(name);
    }

    @PostMapping("/save")
    public Division save(@RequestBody DivisionRequest divisionRequest){

        Zone zone = zoneRepository.findById(java.util.UUID.fromString(divisionRequest.zoneId()))
                .orElseThrow(() ->
                        new NotFoundException("Zone not found"));

        Division division = new Division();
        division.setName(divisionRequest.name());
        division.setZone(zone);

        return divisionService.save(division);
    }

}
