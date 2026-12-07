package com.utl.parque_atracciones.DTOs;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

// Objeto con el que viajan los datos de un artículo del catálogo general del parque (con categoría y precio base)
// entre el cliente (JSON) y la API.

public record ProductoDTO(
        Integer idProducto,

        @NotNull(message = "La categoría es obligatoria")
        @Positive(message = "El id de la categoría debe ser un número positivo")
        Integer idCategoriaProducto,

        String categoria,           // solo lectura

        @NotBlank(message = "El nombre del producto es obligatorio")
        @Size(max = 80, message = "El nombre del producto no puede pasar de 80 caracteres")
        String nombre,

        @Size(max = 200, message = "La descripción no puede pasar de 200 caracteres")
        String descripcion,

        @NotNull(message = "El precio base es obligatorio")
        @DecimalMin(value = "0.01", message = "El precio base debe ser mayor a 0")
        @Digits(integer = 8, fraction = 2, message = "El precio base admite hasta 8 enteros y 2 decimales")
        BigDecimal precioBase) {

    public ProductoDTO {
        nombre = limpiar(nombre);
        descripcion = limpiar(descripcion);
    }

    private static String limpiar(String s) {
        if (s == null) return null;
        String t = s.trim();
        return t.isEmpty() ? null : t;
    }
}
