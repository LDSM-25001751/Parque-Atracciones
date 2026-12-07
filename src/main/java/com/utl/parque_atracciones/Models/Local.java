package com.utl.parque_atracciones.Models;

import java.time.LocalTime;

// Establecimientos del parque donde se vende (boletos, snaks, bebidas, etc.).

public record Local(
        Integer idLocal,
        String nombre,
        String tipo,
        String zona,
        LocalTime horaApertura,
        LocalTime horaCierre)
{}
