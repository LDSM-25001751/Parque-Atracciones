package com.utl.parque_atracciones.DTOs;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDateTime;

// objeto con el que viajan los datos de una venta entre el cliente (JSON) y la API.

public record VentaDTO(
        Integer idVenta,

        @Positive(message = "El id del local debe ser un número positivo")
        Integer idLocal,            // solo se usa al crear; el SP valida que exista, pero no se puede modificar
        String local,               // solo lectura

        @NotNull(message = "El empleado es obligatorio")
        @Positive(message = "El id del empleado debe ser un número positivo")
        Integer idEmpleado,

        @NotNull(message = "El método de pago es obligatorio")
        @Positive(message = "El id del método de pago debe ser un número positivo")
        Integer idMetodoPago,
        String metodoPago,          // solo lectura

        LocalDateTime fechaHora,    // solo lectura
        BigDecimal total) {}        // solo lectura: lo calcula la suma de los detalles
