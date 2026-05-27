package com.infyniteloop.location_service.location.entity.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DivisionRequest(

        @NotBlank(message = "name cannot be blank")
        String name,

        @NotNull(message = "zoneId cannot be null")
        String zoneId
) {
}