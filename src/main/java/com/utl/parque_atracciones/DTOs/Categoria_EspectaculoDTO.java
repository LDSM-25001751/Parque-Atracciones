package com.utl.parque_atracciones.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record Categoria_EspectaculoDTO(

        @Positive(message = "El id de la categoria debe ser un numero positivo")
        Integer idCategoriaEspectaculo,     // se usa al actualizar; se ignora al crear

        @NotBlank(message = "El nombre de la categoria es obligatorio")
        @Size(max = 60, message = "El nombre de la categoria no puede pasar de 60 caracteres")
        String nombre,

        @Size(max = 200, message = "La descripcion no puede pasar de 200 caracteres")
        String descripcion,                 // opcional; el SP normaliza vacios a NULL

        Boolean activo                      // solo lectura / borrado logico en BD
) { }