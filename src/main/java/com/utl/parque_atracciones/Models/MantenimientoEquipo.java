package com.utl.parque_atracciones.Models;

import java.time.LocalDateTime;

public record MantenimientoEquipo(
        Integer idMantenimiento,
        Integer idEquipo,
        String nombreEquipo,
        String nombreAtraccion,
        LocalDateTime fechaAsignacion,
        String observaciones,
        Boolean activo
) {}
