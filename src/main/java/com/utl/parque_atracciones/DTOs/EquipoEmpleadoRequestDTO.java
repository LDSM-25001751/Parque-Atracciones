package com.utl.parque_atracciones.DTOs;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

// El idEquipo se recibe desde la URL y el idEmpleado junto con la fecha se reciben en el cuerpo de la petición
public record EquipoEmpleadoRequestDTO(

        @NotNull(message = "El id del empleado es obligatorio")
        @Positive(message = "El id del empleado debe ser positivo")
        Integer idEmpleado,

        LocalDate fechaAsignacion

) {}
