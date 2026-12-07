package com.utl.parque_atracciones.Models;

public record Equipo_Espectaculo(
        Integer idEquipoEspectaculo,
        Integer idEspectaculo,
        String nombre,
        Boolean activo
) { }