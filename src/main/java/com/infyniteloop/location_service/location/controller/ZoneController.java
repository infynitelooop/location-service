package com.infyniteloop.location_service.location.controller;

import com.infyniteloop.location_service.location.entity.Zone;
import com.infyniteloop.location_service.location.service.ZoneService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/zone")
@RequiredArgsConstructor
public class ZoneController {

    private final ZoneService zoneService;

    @GetMapping("/{name}")
    public Zone findByName(@PathVariable String name){
        return zoneService.findByName(name);
    }

    @PostMapping("/save")
    public Zone save(@RequestBody Zone zone){
        return zoneService.save(zone);
    }
}
