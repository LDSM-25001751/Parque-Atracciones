package com.utl.parque_atracciones.DTOs;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

public record EmpleadoDTO(
        Integer idEmpleado,

        @Positive(message = "El id de la persona debe ser un número positivo")
        Integer idPersona,          // solo se usa al crear; el SP valida que venga

        // Solo lectura: vienen de persona y cargo, se ignoran al crear o actualizar
        String nombre,
        String apellido1,
        String apellido2,
        String telefono,
        String correo,

        @NotNull(message = "El cargo es obligatorio")
        @Positive(message = "El id del cargo debe ser un número positivo")
        Integer idCargo,

        String cargo,

        @Positive(message = "El id del local debe ser un número positivo")
        Integer idLocal,            // opcional

        @NotNull(message = "La fecha de contratación es obligatoria")
        @PastOrPresent(message = "La fecha de contratación no puede ser futura")
        LocalDate fechaContratacion,

        @NotNull(message = "El salario es obligatorio")
        @DecimalMin(value = "0.01", message = "El salario debe ser mayor a 0")
        @Digits(integer = 8, fraction = 2, message = "El salario admite hasta 8 enteros y 2 decimales")
        BigDecimal salario) {}
