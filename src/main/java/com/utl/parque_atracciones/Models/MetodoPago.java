package com.utl.parque_atracciones.Models;

// Representa la forma en que se paga una venta (efectivo, tarjeta, transferencia, etc.)

public record MetodoPago(
        Integer idMetodoPago,
        String nombre)
{}
