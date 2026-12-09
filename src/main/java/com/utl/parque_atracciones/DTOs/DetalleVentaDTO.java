package com.utl.parque_atracciones.DTOs;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

// Objeto con el que viajan los datos de cada renglón de una venta: qué producto se vendió, cuántas piezas,
// a qué precio y cuánto es el subtotal entre el cliente (JSON) y la API.

public record DetalleVentaDTO(
        Integer idDetalleVenta,
        Integer idVenta,            // viene en la URL

        @Positive(message = "El id del producto debe ser un número positivo")
        Integer idProducto,         // solo se usa al crear; el SP valida que venga
        String producto,            // solo lectura

        @NotNull(message = "La cantidad es obligatoria")
        @Min(value = 1, message = "La cantidad debe ser al menos 1")
        @Max(value = 9999, message = "La cantidad no puede pasar de 9999")
        Integer cantidad,

        BigDecimal precioUnitario,  // solo lectura: precio del local al momento de vender
        BigDecimal subtotal) {}     // solo lectura
