package com.utl.parque_atracciones.Models;

public record EquipoEspectaculo(
        Integer idEquipoEspectaculo,
        Integer idEspectaculo,
        String nombre,
        Boolean activo
) { }