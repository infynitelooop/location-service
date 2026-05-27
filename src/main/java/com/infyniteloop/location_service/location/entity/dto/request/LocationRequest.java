package com.infyniteloop.location_service.location.entity.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record LocationRequest(

        @NotBlank(message = "name cannot be blank")
        String name,

        @NotNull(message = "divisionId cannot be null")
        String divisionId
) {
}