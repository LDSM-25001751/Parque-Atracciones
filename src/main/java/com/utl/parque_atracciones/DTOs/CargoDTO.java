package com.utl.parque_atracciones.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CargoDTO(
        Integer idCargo,

        @NotBlank(message = "El nombre del cargo es obligatorio")
        @Size(max = 60, message = "El nombre del cargo no puede pasar de 60 caracteres")
        String nombre,

        @Size(max = 200, message = "La descripción no puede pasar de 200 caracteres")
        String descripcion) {

    // Limpia los datos apenas se construye el DTO, antes de validar
    public CargoDTO {
        nombre = limpiar(nombre);
        descripcion = limpiar(descripcion);
    }

    private static String limpiar(String s) {
        if (s == null) return null;
        String t = s.trim();
        return t.isEmpty() ? null : t;
    }
}