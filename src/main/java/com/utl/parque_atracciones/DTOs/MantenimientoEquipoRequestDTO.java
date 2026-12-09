package com.utl.parque_atracciones.DTOs;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record MantenimientoEquipoRequestDTO(

        @NotNull(message = "El ID del equipo es obligatorio")
        @Positive(message = "El ID del equipo debe ser positivo")
        Integer idEquipo,

        LocalDateTime fechaAsignacion,

        @Size(max = 255, message = "Las observaciones no pueden superar 255 caracteres")
        String observaciones

) {}