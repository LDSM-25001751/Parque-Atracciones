package com.utl.parque_atracciones.Models;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record Mantenimiento(
        Integer idMantenimiento,
        Integer idReporte,
        String tipo,
        LocalDate fechaProgramada,
        LocalDateTime fechaInicio,
        LocalDateTime fechaFin,
        String estado,
        String observaciones,
        Boolean activo
) {}