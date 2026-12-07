package com.utl.parque_atracciones.Models;

import java.time.LocalDateTime;

public record   Reporte(
        Integer idReporte,
        Integer idTipoReporte,
        String tipoReporte,         // nombre del tipo (solo lectura)
        Integer idEmpleado,
        Integer idAtraccion,
        String descripcion,
        LocalDateTime fechaHora,    // la pone la base de datos
        String estado) {}
