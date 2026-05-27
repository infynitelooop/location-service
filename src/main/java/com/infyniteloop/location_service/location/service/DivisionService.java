package com.infyniteloop.location_service.location.service;

import com.infyniteloop.location_service.location.entity.Division;
import com.infyniteloop.location_service.location.repository.DivisionRepository;
import exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DivisionService {

    private final DivisionRepository divisionRepository;

    public Division findByName(String name) {
        return divisionRepository.findByName(name)
                .orElseThrow(() -> new NotFoundException("Division not found" + name));
    }

    public Division save(Division division) {
        return divisionRepository.save(division);
    }
}
