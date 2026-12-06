package com.utl.parque_atracciones.DTOs;

import java.time.LocalDate;

public record Persona(
    Integer idPersona,
    String nombre,
    String apellido1,
    String apellido2,
    LocalDate fechaNacimiento,
    String genero,
    String telefono,
    String correo) {}


