package com.utl.parque_atracciones.DTOs;

import java.time.LocalDateTime;

public record ReporteResumenDTO(
        Integer idReporte,
        Integer idTipoReporte,
        Integer idEmpleado,
        Integer idAtraccion,
        String descripcion,
        LocalDateTime fechaHora,
        String estado,
        Integer totalMantenimientos
) {}
