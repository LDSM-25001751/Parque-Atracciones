package com.utl.parque_atracciones.Models;

import java.time.LocalTime;

public record Espectaculo (
        Integer idEspectaculo,
        Integer idCategoriaEspectaculo,
        String nombre,
        String descripcion,
        Integer duracionMin,
        String zona,
        LocalTime horaInicio,
        Boolean activo
){ }
