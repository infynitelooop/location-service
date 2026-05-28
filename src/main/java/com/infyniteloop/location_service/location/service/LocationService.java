package com.infyniteloop.location_service.location.service;

import com.infyniteloop.location_service.location.entity.Lobby;
import com.infyniteloop.location_service.location.repository.LobbyRepository;
import exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LocationService {

    private final LobbyRepository lobbyRepository;

    public Lobby findByLobbyCode(String lobbyCode) {
        return lobbyRepository.findByLobbyCode(lobbyCode)
                .orElseThrow(() -> new NotFoundException( " Lobby not found : " + lobbyCode));
    }



    public Lobby save(Lobby lobby) {
        return lobbyRepository.save(lobby);
    }
}
