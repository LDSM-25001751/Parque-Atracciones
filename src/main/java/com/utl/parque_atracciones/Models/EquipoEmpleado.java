package com.utl.parque_atracciones.Models;

import java.time.LocalDate;

// La clase utiliza LocalDate porque fecha_asignacion es de tipo DATE, no DATETIME
public record EquipoEmpleado(

        Integer idEquipo,
        Integer idEmpleado,
        LocalDate fechaAsignacion,
        Boolean activo

) {}