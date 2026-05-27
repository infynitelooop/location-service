package com.infyniteloop.location_service.location.repository;

import com.infyniteloop.location_service.location.entity.Division;
import com.infyniteloop.location_service.location.entity.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface LocationRepository extends JpaRepository<Location, UUID> {

    Optional<Location> findByName(String locationName);
    List<Location> findByDivision(Division division);
}
