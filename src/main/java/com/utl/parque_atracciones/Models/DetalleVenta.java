package com.utl.parque_atracciones.Models;

import java.math.BigDecimal;

// Representa cada renglón de una venta: qué producto se vendió, cuántas piezas, a qué precio y cuánto es el subtotal.

public record DetalleVenta(
        Integer idDetalleVenta,
        Integer idVenta,
        Integer idProducto,
        String producto,            // solo lectura
        Integer cantidad,
        BigDecimal precioUnitario,
        BigDecimal subtotal) {}
