package com.infyniteloop.location_service.location.repository;

import com.infyniteloop.location_service.location.entity.Division;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;


@Repository
public interface DivisionRepository extends JpaRepository<Division, UUID> {
    Optional<Division> findByName(String name);
}
