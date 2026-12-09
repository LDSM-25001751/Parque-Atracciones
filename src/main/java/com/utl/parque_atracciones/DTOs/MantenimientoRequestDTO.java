package com.utl.parque_atracciones.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record MantenimientoRequestDTO(

        Integer idReporte,

        @NotBlank(message = "El tipo de mantenimiento es obligatorio")
        @Pattern(
                regexp = "PREVENTIVO|CORRECTIVO",
                message = "El tipo debe ser PREVENTIVO o CORRECTIVO"
        )
        String tipo,

        @NotNull(message = "La fecha programada es obligatoria")
        LocalDate fechaProgramada,

        @Size(max = 250, message = "Las observaciones no pueden superar 250 caracteres")
        String observaciones

) {}
