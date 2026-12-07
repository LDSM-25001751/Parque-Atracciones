package com.utl.parque_atracciones.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.time.LocalTime;

public record EspectaculoDTO(
        Integer idEspectaculo,

        @NotNull(message = "La categoria del espectaculo es obligatoria")
        @Positive(message = "El id de la categoria debe ser un numero positivo")
        Integer idCategoriaEspectaculo,

        @NotBlank(message = "El nombre del espectaculo es obligatorio")
        @Size(max = 80, message = "El nombre no puede pasar de 80 caracteres")
        String nombre,

        @Size(max = 250, message = "La descripcion no puede pasar de 250 caracteres")
        String descripcion,

        @Positive(message = "La duracion debe ser mayor a 0 minutos")
        Integer duracionMin,

        @Size(max = 60, message = "La zona no puede pasar de 60 caracteres")
        String zona,

        LocalTime horaInicio,

        Boolean activo
) {
    public EspectaculoDTO {
        nombre = limpiar(nombre);
        descripcion = limpiar(descripcion);
        zona = limpiar(zona);
    }

    private static String limpiar(String s) {
        if (s == null) return null;
        String t = s.trim();
        return t.isEmpty() ? null : t;
    }
}