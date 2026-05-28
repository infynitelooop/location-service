package com.infyniteloop.location_service.location.entity;


import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Zone {

    @Id
    @GeneratedValue
    private UUID zoneId;

    private String code;

    private String name;

    private String hq;

    public Zone(String code, String name, String hq) {
        this.code = code;
        this.name = name;
        this.hq = hq;
    }

    @OneToMany(mappedBy = "zone", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Division> divisions;

    public void addDivision(Division division) {
        if(this.divisions == null) {
            this.divisions = new ArrayList<>();
        }
        this.divisions.add(division);
        division.setZone(this);
    }

}