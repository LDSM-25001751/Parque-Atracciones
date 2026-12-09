package com.utl.parque_atracciones.Models;

import java.time.LocalDate;

// Representa el resultado obtenido desde la base de datos.
// Utilizamos record porque es una clase destinada a transportar datos y no necesitas setters
public record Atraccion (

        Integer idAtraccion,
        String nombre,
        String descripcion,
        Integer estaturaMinimaCm,
        Integer capacidad,
        String estado,
        LocalDate fechaApertura,
        Boolean activo

){}

