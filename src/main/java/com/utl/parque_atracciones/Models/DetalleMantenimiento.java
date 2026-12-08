package com.utl.parque_atracciones.Models;

import java.math.BigDecimal;

public record DetalleMantenimiento(

        Integer idDetalleMantenimiento,
        Integer idMantenimiento,
        Integer idAtraccion,
        String descripcionTrabajo,
        BigDecimal costo,
        Boolean activo

) {}