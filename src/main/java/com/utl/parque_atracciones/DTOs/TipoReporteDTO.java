package com.utl.parque_atracciones.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TipoReporteDTO(
        Integer idTipoReporte,

        @NotBlank(message = "El nombre del tipo de reporte es obligatorio")
        @Size(max = 60, message = "El nombre no puede pasar de 60 caracteres")
        String nombre,

        @Size(max = 200, message = "La descripción no puede pasar de 200 caracteres")
        String descripcion) {

    // Limpia los datos apenas se construye el DTO, antes de validar
    public TipoReporteDTO {
        nombre = limpiar(nombre);
        descripcion = limpiar(descripcion);
    }

    private static String limpiar(String s) {
        if (s == null) return null;
        String t = s.trim();
        return t.isEmpty() ? null : t;
    }
}