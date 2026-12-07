package com.utl.parque_atracciones.DTOs;


// Objeto con el que viajan los datos de los establecimientos (restaurantes, taquillas)
// entre el cliente (JSON) y la API.

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalTime;

public record LocalDTO (
        Integer idLocal,

        @NotBlank (message = "El nombre del establecimiento es obligatorio")
        @Size (max = 80, message = "El nombre del establecimiento no puede sobrepasar 80 caracteres")
        String nombre,

        @NotBlank (message = "El tipo de establecimiento es obligatorio")
        @Pattern(regexp = "RESTAURANTE|TIENDA|SNACK|BEBIDAS|OTRO",
                message = "El tipo debe ser RESTAURANTE, TIENDA, SNACK, BEBIDAS u OTRO")
        String tipo,

        @Size (max = 60, message = "La zona no puede pasar de 60 caracteres")
        String zona,

        LocalTime horaApertura,   // formato HH:mm; se tiene que incluir horaCierre o ninguna
        LocalTime horaCierre) {

        public LocalDTO {
                nombre = limpiar(nombre);
                zona = limpiar (zona);
                tipo = limpiar(tipo);
                if (tipo != null) tipo = tipo.toUpperCase();
        }

        private static String limpiar (String s) {
                if (s == null) return null;
                String t = s.trim();
                return t.isEmpty() ? null : t;
        }

}
