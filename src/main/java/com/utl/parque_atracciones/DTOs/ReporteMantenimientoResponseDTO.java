package com.utl.parque_atracciones.DTOs;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record ReporteMantenimientoResponseDTO(
        Integer idMantenimiento,
        String tipo,
        LocalDate fechaProgramada,
        LocalDateTime fechaInicio,
        LocalDateTime fechaFin,
        String estado,
        String observaciones
) {}
