package com.utl.parque_atracciones.DTOs;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record ResenaDTO(
        Integer idResena,

        @Positive(message = "El id del visitante debe ser un número positivo")
        Integer idVisitante,        // solo se usa al crear; el SP valida que venga

        @Positive(message = "El id de la atracción debe ser un número positivo")
        Integer idAtraccion,        // solo uno de idAtraccion o idLocal

        @Positive(message = "El id del local debe ser un número positivo")
        Integer idLocal,

        @NotNull(message = "La calificación es obligatoria")
        @Min(value = 1, message = "La calificación debe estar entre 1 y 5")
        @Max(value = 5, message = "La calificación debe estar entre 1 y 5")
        Integer calificacion,

        @Size(max = 300, message = "El comentario no puede pasar de 300 caracteres")
        String comentario,

        LocalDateTime fecha) {      // solo lectura

    // Limpia los datos apenas se construye el DTO, antes de validar
    public ResenaDTO {
        comentario = limpiar(comentario);
    }

    private static String limpiar(String s) {
        if (s == null) return null;
        String t = s.trim();
        return t.isEmpty() ? null : t;
    }
}