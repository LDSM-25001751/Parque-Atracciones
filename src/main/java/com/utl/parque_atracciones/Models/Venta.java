package com.utl.parque_atracciones.Models;

import java.math.BigDecimal;
import java.time.LocalDateTime;

// Representa una venta de un producto qué local la hizo, qué empleado atendió,
// qué método de pago se usó, cuándo ocurrió y el total.

public record Venta(
        Integer idVenta,
        Integer idLocal,
        String local,               // solo lectura
        Integer idEmpleado,
        Integer idMetodoPago,
        String metodoPago,          // solo lectura
        LocalDateTime fechaHora,
        BigDecimal total) {}
