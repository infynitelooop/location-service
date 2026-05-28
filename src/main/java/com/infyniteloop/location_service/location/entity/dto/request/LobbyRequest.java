package com.infyniteloop.location_service.location.entity.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record LobbyRequest(

        @NotBlank(message = "name cannot be blank")
        String lobbyCode,

        @NotBlank(message = "name cannot be blank")
        String lobbyName,

        @NotNull(message = "divisionId cannot be null")
        String divisionId
) {
}