package com.utl.parque_atracciones.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record Equipo_EspectaculoDTO(

        @Positive(message = "El id del equipo debe ser un numero positivo")
        Integer idEquipoEspectaculo,     // se usa al actualizar; se ignora al crear

        @NotNull(message = "El espectaculo es obligatorio")
        @Positive(message = "El id del espectaculo debe ser un numero positivo")
        Integer idEspectaculo,          // FK hacia espectaculo

        @NotBlank(message = "El nombre del equipo es obligatorio")
        @Size(max = 80, message = "El nombre del equipo no puede pasar de 80 caracteres")
        String nombre,                  // el SP aplica TRIM y valida longitud max 80

        Boolean activo                  // solo lectura / borrado logico en BD
) { }