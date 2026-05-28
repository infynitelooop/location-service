package com.infyniteloop.location_service.location.controller;


import com.infyniteloop.location_service.location.entity.Division;
import com.infyniteloop.location_service.location.entity.Lobby;
import com.infyniteloop.location_service.location.entity.dto.request.LobbyRequest;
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
public class LobbyController {

    private final LocationService locationService;
    private final DivisionRepository divisionRepository;

    @GetMapping("/{lobbyCode}")
    public Lobby findByName(@PathVariable String lobbyCode){
        Lobby byLobbyCode = locationService.findByLobbyCode(lobbyCode);
        return byLobbyCode;
    }

    @PostMapping
    public Lobby save(@RequestBody LobbyRequest locationRequest){

        Division division = divisionRepository.findById(java.util.UUID.fromString(locationRequest.divisionId()))
                .orElseThrow(() ->
                        new NotFoundException("Division not found"));

        Lobby lobby = Lobby.builder().lobbyCode(locationRequest.lobbyCode())
                .lobbyName(locationRequest.lobbyName())
                .division(division).build();


        return locationService.save(lobby);
    }
}
