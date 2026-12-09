package com.utl.parque_atracciones.Models;

// Representa los datos que recuperamos de MySQL
public record Equipo (
  Integer idEquipo,
  Integer idAtraccion,
  String nombre,
  String descripcion,
  Boolean activo
) {}
