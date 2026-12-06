package com.utl.parque_atracciones.Models;

// Representa el grupo al que pertenece un producto (comida,
// bebida, souvenir, etc.).

public record CategoriaProducto (
    Integer idCategoriaProducto,
    String nombre,
    String descripcion)
{}
