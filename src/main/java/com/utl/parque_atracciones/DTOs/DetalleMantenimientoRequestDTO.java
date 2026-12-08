package com.utl.parque_atracciones.DTOs;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record DetalleMantenimientoRequestDTO(

        @NotNull(message = "El mantenimiento es obligatorio")
        @Positive(message = "El id del mantenimiento debe ser positivo")
        Integer idMantenimiento,

        @NotNull(message = "La atracción es obligatoria")
        @Positive(message = "El id de la atracción debe ser positivo")
        Integer idAtraccion,

        @NotBlank(message = "La descripción del trabajo es obligatoria")
        @Size(max = 250, message = "La descripción admite máximo 250 caracteres")
        String descripcionTrabajo,

        //Usaremos BigDecimal para el costo, ya que corresponde al tipo DECIMAL(10,2)
        //de MySQL y evita errores de precisión
        @NotNull(message = "El costo es obligatorio")
        @DecimalMin(value = "0.00", message = "El costo no puede ser negativo")
        @Digits(integer = 8, fraction = 2,
                message = "El costo admite hasta 8 enteros y 2 decimales")
        BigDecimal costo


) {}
