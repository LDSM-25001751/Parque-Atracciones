package com.utl.parque_atracciones.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record PersonaDTO(
        Integer idPersona,

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 60, message = "El nombre no puede pasar de 60 caracteres")
        String nombre,

        @NotBlank(message = "El primer apellido es obligatorio")
        @Size(max = 60, message = "El primer apellido no puede pasar de 60 caracteres")
        String apellido1,

        @Size(max = 60, message = "El segundo apellido no puede pasar de 60 caracteres")
        String apellido2,

        @PastOrPresent(message = "La fecha de nacimiento no puede ser futura")
        LocalDate fechaNacimiento,

        @Pattern(regexp = "M|F|OTRO", message = "El género debe ser M, F u OTRO")
        String genero,

        @NotBlank(message = "El teléfono es obligatorio")
        @Pattern(regexp = "\\d{10}", message = "El teléfono debe tener exactamente 10 dígitos numéricos")
        String telefono,

        @Size(max = 100, message = "El correo no puede pasar de 100 caracteres")
        @Pattern(regexp = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$",
                message = "El correo no tiene un formato válido")
        String correo) {

    // Limpia los datos apenas se construye el DTO, antes de validar
    public PersonaDTO {
        nombre = limpiar(nombre);
        apellido1 = limpiar(apellido1);
        apellido2 = limpiar(apellido2);
        genero = limpiar(genero) == null ? null : limpiar(genero).toUpperCase();
        telefono = limpiar(telefono);
        correo = limpiar(correo);
    }

    private static String limpiar(String s) {
        if (s == null) return null;
        String t = s.trim();
        return t.isEmpty() ? null : t;
    }
}

