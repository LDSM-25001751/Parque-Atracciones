package com.utl.parque_atracciones.Models;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Empleado(
        Integer idEmpleado,
        Integer idPersona,
        String nombre,          // datos de la persona (solo lectura)
        String apellido1,
        String apellido2,
        String telefono,
        String correo,
        Integer idCargo,
        String cargo,           // nombre del cargo (solo lectura)
        Integer idLocal,        // puede ser null
        LocalDate fechaContratacion,
        BigDecimal salario) {}
