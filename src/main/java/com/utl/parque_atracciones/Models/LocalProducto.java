package com.utl.parque_atracciones.Models;

import java.math.BigDecimal;

// Representa la relación entre un local y un producto: qué productos vende cada local, con su
// precio y stock.

public record LocalProducto(
        Integer idLocal,
        String local,               // nombre del local (solo lectura)
        Integer idProducto,
        String producto,            // nombre del producto (solo lectura)
        BigDecimal precio,
        Integer stock)
{}

