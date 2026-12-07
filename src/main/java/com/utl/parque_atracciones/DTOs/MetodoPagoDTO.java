package com.utl.parque_atracciones.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// objeto con el que viajan los datos de la forma en que se paga una venta (efectivo, tarjeta, transferencia, etc.) entre el cliente (JSON) y la API.

public record MetodoPagoDTO(
        Integer idMetodoPago,

        @NotBlank(message = "El nombre del método de pago es obligatorio")
        @Size(max = 40, message = "El nombre del método de pago no puede pasar de 40 caracteres")
        String nombre) {

        public MetodoPagoDTO {
                nombre = limpiar(nombre);
        }

        private static String limpiar(String s) {
                if (s == null) return null;
                String t = s.trim();
                return t.isEmpty() ? null : t;
        }
}
