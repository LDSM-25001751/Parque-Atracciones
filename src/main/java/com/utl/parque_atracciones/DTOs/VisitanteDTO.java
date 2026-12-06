package com.utl.parque_atracciones.DTOs;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public record VisitanteDTO(
        Integer idVisitante,

        @Positive(message = "El id de la persona debe ser un número positivo")
        Integer idPersona,

        // Solo lectura: vienen de la tabla persona y se ignoran al crear o actualizar
        String nombre,
        String apellido1,
        String apellido2,
        String telefono,
        String correo,
        LocalDate fechaRegistro,

        @Min(value = 50, message = "La estatura mínima es 50 cm")
        @Max(value = 250, message = "La estatura máxima es 250 cm")
        Integer estaturaCm) {}