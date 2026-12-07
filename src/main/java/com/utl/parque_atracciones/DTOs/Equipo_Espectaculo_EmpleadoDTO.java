package com.utl.parque_atracciones.DTOs;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record Equipo_Espectaculo_EmpleadoDTO(

        @NotNull(message = "El equipo de espectaculo es obligatorio")
        @Positive(message = "El id del equipo de espectaculo debe ser un numero positivo")
        Integer idEquipoEspectaculo,    // parte de la PK compuesta y FK hacia equipo_espectaculo

        @NotNull(message = "El empleado es obligatorio")
        @Positive(message = "El id del empleado debe ser un numero positivo")
        Integer idEmpleado,             // parte de la PK compuesta y FK hacia empleado

        @Size(max = 60, message = "El rol no puede pasar de 60 caracteres")
        String rol,                     // opcional en tabla; max 60 caracteres

        Boolean activo                  // solo lectura / borrado logico en BD
) { }