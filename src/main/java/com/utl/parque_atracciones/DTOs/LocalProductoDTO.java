package com.utl.parque_atracciones.DTOs;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

// Objeto con el que viajan los datos de los establecimientos y su relación con los productos
// entre el cliente (JSON) y la API.

public record LocalProductoDTO(
        Integer idLocal,            // viene en la URL
        String local,               // solo lectura

        @Positive(message = "El id del producto debe ser un número positivo")
        Integer idProducto,         // solo se usa al crear; el SP valida que exista
        String producto,            // solo lectura

        @DecimalMin(value = "0.01", message = "El precio debe ser mayor a 0")
        @Digits(integer = 8, fraction = 2, message = "El precio admite hasta 8 enteros y 2 decimales")
        BigDecimal precio,          // al crear es opcional (usa el precio base); al actualizar es obligatorio

        @Min(value = 0, message = "El stock no puede ser negativo")
        @Max(value = 1000000, message = "El stock no puede pasar de 1,000,000")
        Integer stock) {}           // solo al crear (opcional, por defecto 0); después se mueve con /stock o con ventas
