package com.utl.parque_atracciones.Models;

public record Equipo_Espectaculo_Empleado(
        Integer idEquipoEspectaculo,
        Integer idEmpleado,
        String rol,
        Boolean activo
) { }