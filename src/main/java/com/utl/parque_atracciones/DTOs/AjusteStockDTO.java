package com.utl.parque_atracciones.DTOs;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

// Cuerpo de la petición para mover el stock a mano. Trae solo la cantidad: un número positivo suma mercancía (entrada)
// y uno negativo la resta (merma o salida). Valida que venga y que esté entre -1,000,000 y 1,000,000; que el stock
// final no quede negativo lo valida el stored procedure.

public record AjusteStockDTO(
        @NotNull(message = "La cantidad del ajuste es obligatoria")
        @Min(value = -1000000, message = "El ajuste no puede ser menor a -1,000,000")
        @Max(value = 1000000, message = "El ajuste no puede ser mayor a 1,000,000")
        Integer cantidad) {}        // positivo = entra mercancía, negativo = salida/merma
