package com.infyniteloop.location_service.location.repository;

import com.infyniteloop.location_service.location.entity.Division;
import com.infyniteloop.location_service.location.entity.Lobby;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface LobbyRepository extends JpaRepository<Lobby, UUID> {

    Optional<Lobby> findByLobbyCode(String lobbyCode);
    List<Lobby> findByDivision(Division division);
}
