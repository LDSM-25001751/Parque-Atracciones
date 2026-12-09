package com.utl.parque_atracciones.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

// Este DTO recibirá los datos del usuario.
public record EquipoRequestDTO (
        @NotNull(message = "La atracción es obligatoria")
        @Positive(message = "El id de la atracción debe ser positivo")
        Integer idAtraccion,

        @NotBlank(message = "El nombre del equipo es obligatorio")
        @Size(max = 80, message = "El nombre admite máximo 80 caracteres")
        String nombre,

        @Size(max = 200, message = "La descripción admite máximo 200 caracteres")
        String descripcion
) {}
