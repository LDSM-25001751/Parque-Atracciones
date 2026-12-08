package com.utl.parque_atracciones.Controllers;

import com.utl.parque_atracciones.DTOs.EquipoEmpleadoRequestDTO;
import com.utl.parque_atracciones.Models.EquipoEmpleado;
import com.utl.parque_atracciones.Services.EquipoEmpleadoService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Los endpoints utilizan ambos identificadores en la URL para localizar una asignacion especifica
@RestController
@RequestMapping("/api/equipos/{idEquipo}/empleados")
public class EquipoEmpleadoController {

    private final EquipoEmpleadoService service;

    public EquipoEmpleadoController(EquipoEmpleadoService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<EquipoEmpleado> create(
            @PathVariable Integer idEquipo,
            @Valid @RequestBody EquipoEmpleadoRequestDTO dto) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.create(idEquipo, dto));
    }

    // GET ALL
    @GetMapping("/todos")
    public ResponseEntity<List<EquipoEmpleado>> findAll() {

        return ResponseEntity.ok(service.findAll());
    }

    // GET BY ID COMPUESTO
    @GetMapping("/{idEmpleado}")
    public ResponseEntity<EquipoEmpleado> findById(
            @PathVariable Integer idEquipo,
            @PathVariable Integer idEmpleado) {

        return ResponseEntity.ok(
                service.findById(idEquipo, idEmpleado)
        );
    }

    // UPDATE
    @PutMapping("/{idEmpleado}")
    public ResponseEntity<Void> update(
            @PathVariable Integer idEquipo,
            @PathVariable Integer idEmpleado,
            @Valid @RequestBody EquipoEmpleadoRequestDTO dto) {

        service.update(idEquipo, idEmpleado, dto);

        return ResponseEntity.noContent().build();
    }

    // DELETE LOGICO
    @DeleteMapping("/{idEmpleado}")
    public ResponseEntity<Void> delete(
            @PathVariable Integer idEquipo,
            @PathVariable Integer idEmpleado) {

        service.delete(idEquipo, idEmpleado);

        return ResponseEntity.noContent().build();
    }

    // REACTIVAR
    @PatchMapping("/{idEmpleado}/reactivar")
    public ResponseEntity<Void> reactivar(
            @PathVariable Integer idEquipo,
            @PathVariable Integer idEmpleado) {

        service.reactivar(idEquipo, idEmpleado);

        return ResponseEntity.noContent().build();
    }
}