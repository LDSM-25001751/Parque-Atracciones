package com.utl.parque_atracciones.DTOs;

// objeto con el que viajan los datos del grupo al que pertenecen los productos (comida, boleto, bebida, souvenir, etc.)
// entre el cliente (JSON) y la API.


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoriaProductoDTO (
        Integer idCategoriaProducto,

        @NotBlank (message = "El nombre de la categoría es obligatorio")
        @Size (max = 60, message = "El nombre de la categoría no puede pasar de 60 caracteres")
        String nombre,

        @Size (max = 200, message = "La descripción no puede exceder 200 caracteres")
        String descripcion
        )
{
    public CategoriaProductoDTO {
        nombre = limpiar(nombre);
        descripcion = limpiar(descripcion);
    }


private static String limpiar (String s) {
    if (s == null) return null;
    String t = s.trim();
    return t.isEmpty() ? null : t;
    }
}