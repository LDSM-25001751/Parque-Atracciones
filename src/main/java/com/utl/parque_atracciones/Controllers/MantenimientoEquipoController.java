package com.utl.parque_atracciones.Controllers;

import com.utl.parque_atracciones.DTOs.MantenimientoEquipoRequestDTO;
import com.utl.parque_atracciones.Models.MantenimientoEquipo;
import com.utl.parque_atracciones.Services.MantenimientoEquipoService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mantenimientos")
public class MantenimientoEquipoController {

    private final MantenimientoEquipoService service;

    public MantenimientoEquipoController(
            MantenimientoEquipoService service) {

        this.service = service;
    }

    @PostMapping("/{idMantenimiento}/equipos")
    public ResponseEntity<Void> create(
            @PathVariable Integer idMantenimiento,
            @Valid @RequestBody MantenimientoEquipoRequestDTO dto) {

        service.create(idMantenimiento, dto);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/{idMantenimiento}/equipos/{idEquipo}")
    public ResponseEntity<Void> update(
            @PathVariable Integer idMantenimiento,
            @PathVariable Integer idEquipo,
            @Valid @RequestBody MantenimientoEquipoRequestDTO dto) {

        if (!idEquipo.equals(dto.idEquipo())) {
            throw new IllegalArgumentException(
                    "El ID del equipo del cuerpo debe coincidir con el de la URL"
            );
        }

        service.update(idMantenimiento, idEquipo, dto);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/equipos")
    public ResponseEntity<List<MantenimientoEquipo>> getAll() {

        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{idMantenimiento}/equipos/{idEquipo}")
    public ResponseEntity<MantenimientoEquipo> getById(
            @PathVariable Integer idMantenimiento,
            @PathVariable Integer idEquipo) {

        return ResponseEntity.ok(
                service.getById(idMantenimiento, idEquipo)
        );
    }

    @DeleteMapping("/{idMantenimiento}/equipos/{idEquipo}")
    public ResponseEntity<Void> delete(
            @PathVariable Integer idMantenimiento,
            @PathVariable Integer idEquipo) {

        service.delete(idMantenimiento, idEquipo);

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{idMantenimiento}/equipos/{idEquipo}/reactivar")
    public ResponseEntity<Void> reactivar(
            @PathVariable Integer idMantenimiento,
            @PathVariable Integer idEquipo) {

        service.reactivar(idMantenimiento, idEquipo);

        return ResponseEntity.noContent().build();
    }
}