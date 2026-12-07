package com.utl.parque_atracciones.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record ReporteDTO(
        Integer idReporte,

        @NotNull(message = "El tipo de reporte es obligatorio")
        @Positive(message = "El id del tipo de reporte debe ser un número positivo")
        Integer idTipoReporte,

        String tipoReporte,         // solo lectura

        @Positive(message = "El id del empleado debe ser un número positivo")
        Integer idEmpleado,         // solo se usa al crear; el SP valida que venga

        @Positive(message = "El id de la atracción debe ser un número positivo")
        Integer idAtraccion,        // solo se usa al crear; el SP valida que venga

        @NotBlank(message = "La descripción es obligatoria")
        @Size(max = 300, message = "La descripción no puede pasar de 300 caracteres")
        String descripcion,

        LocalDateTime fechaHora,    // solo lectura

        @Pattern(regexp = "ABIERTO|EN_REVISION|CERRADO",
                message = "El estado debe ser ABIERTO, EN_REVISION o CERRADO")
        String estado) {            // al crear se ignora (nace ABIERTO); al actualizar es obligatorio

    // Limpia los datos apenas se construye el DTO, antes de validar
    public ReporteDTO {
        descripcion = limpiar(descripcion);
        String e = limpiar(estado);
        estado = e == null ? null : e.toUpperCase();
    }

    private static String limpiar(String s) {
        if (s == null) return null;
        String t = s.trim();
        return t.isEmpty() ? null : t;
    }
}