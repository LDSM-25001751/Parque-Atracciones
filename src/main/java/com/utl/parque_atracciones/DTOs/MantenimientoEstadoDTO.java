package com.utl.parque_atracciones.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record MantenimientoEstadoDTO(

        @NotBlank(message = "El nuevo estado es obligatorio")
        @Pattern(
                regexp = "EN_PROCESO|FINALIZADO|CANCELADO",
                message = "El estado solicitado no es válido"
        )
        String estado

) {}
