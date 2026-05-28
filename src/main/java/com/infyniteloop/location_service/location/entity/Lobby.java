package com.infyniteloop.location_service.location.entity;


import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Lobby {

    @Id
    @GeneratedValue
    private UUID locationId;

    private String lobbyCode;

    private String lobbyName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "division_id")
    @JsonBackReference
    private Division division;


    @Builder
    public Lobby(String lobbyName, String lobbyCode, Division division) {
        this.lobbyName = lobbyName;
        this.lobbyCode = lobbyCode;
        this.division = division;
    }
}