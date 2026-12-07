package com.utl.parque_atracciones.Models;

public record EquipoEspectaculoEmpleado(
        Integer idEquipoEspectaculo,
        Integer idEmpleado,
        String rol,
        Boolean activo
) { }