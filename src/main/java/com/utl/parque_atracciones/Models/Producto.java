package com.utl.parque_atracciones.Models;

import java.math.BigDecimal;

//Artículos del catálogo general del parque con su categoría y un precio base.

public record Producto(
        Integer idProducto,
        Integer idCategoriaProducto,
        String categoria,           // nombre de la categoría (solo lectura)
        String nombre,
        String descripcion,
        BigDecimal precioBase) {}