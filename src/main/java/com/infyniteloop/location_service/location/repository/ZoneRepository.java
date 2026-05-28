package com.infyniteloop.location_service.location.repository;

import com.infyniteloop.location_service.location.entity.Zone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ZoneRepository extends JpaRepository<Zone, UUID> {
    Optional<Zone> findByCode(String code);
    Optional<Zone> findByName(String name);
}


