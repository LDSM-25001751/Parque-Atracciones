package com.utl.parque_atracciones.Models;

import java.time.LocalDate;

public record Visitante(
        Integer idVisitante,
        Integer idPersona,
        String nombre,          // datos de la persona (solo lectura)
        String apellido1,
        String apellido2,
        String telefono,
        String correo,
        LocalDate fechaRegistro,
        Integer estaturaCm) {}