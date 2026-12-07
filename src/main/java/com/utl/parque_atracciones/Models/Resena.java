package com.utl.parque_atracciones.Models;

import java.time.LocalDateTime;

public record Resena(
        Integer idResena,
        Integer idVisitante,
        Integer idAtraccion,        // null si la reseña es de un local
        Integer idLocal,            // null si la reseña es de una atracción
        Integer calificacion,
        String comentario,
        LocalDateTime fecha) {}     // la pone la base de datos