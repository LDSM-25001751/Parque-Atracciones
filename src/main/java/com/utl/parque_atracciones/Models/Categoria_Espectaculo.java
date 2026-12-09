package com.utl.parque_atracciones.Models;

public record Categoria_Espectaculo(
        Integer idCategoriaEspectaculo,
        String nombre,
        String descripcion,
        Boolean activo
) { }