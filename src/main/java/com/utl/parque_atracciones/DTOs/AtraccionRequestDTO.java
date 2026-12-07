package com.utl.parque_atracciones.DTOs;


import jakarta.validation.constraints.*;

import java.time.LocalDate;

// Este DTO representa los datos que recibimos al crear o actualizar una atracción

public record AtraccionRequestDTO(

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 80, message = "El nombre admite máximo 80 caracteres")
        String nombre,

        @Size(max = 250, message = "La descripción admite máximo 250 caracteres")
        String descripcion,

        @Min(value = 1, message = "La estatura mínima debe ser de al menos 1 cm")
        @Max(value = 300, message = "La estatura mínima no puede superar 300 cm")
        Integer estaturaMinimaCm,

        @NotNull(message = "La capacidad es obligatoria")
        @Positive(message = "La capacidad debe ser mayor que cero")
        Integer capacidad,

        @NotBlank(message = "El estado es obligatorio")
        @Pattern(
                regexp = "OPERATIVA|MANTENIMIENTO|CERRADA",
                message = "El estado debe ser OPERATIVA, MANTENIMIENTO o CERRADA"
        )
        String estado,

        LocalDate fechaApertura

) {}
