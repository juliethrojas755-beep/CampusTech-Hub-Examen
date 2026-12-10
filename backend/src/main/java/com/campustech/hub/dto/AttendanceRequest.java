package com.campustech.hub.dto;

import jakarta.validation.constraints.NotNull;

public record AttendanceRequest(

        @NotNull(message = "La asistencia es obligatorio")
        Boolean active
) {
}
