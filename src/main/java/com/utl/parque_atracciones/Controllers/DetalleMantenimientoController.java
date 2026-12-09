package com.utl.parque_atracciones.Controllers;

import com.utl.parque_atracciones.DTOs.DetalleMantenimientoRequestDTO;
import com.utl.parque_atracciones.Models.DetalleMantenimiento;
import com.utl.parque_atracciones.Services.DetalleMantenimientoService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/detalles-mantenimiento")
public class DetalleMantenimientoController {

    private final DetalleMantenimientoService service;

    public DetalleMantenimientoController(
            DetalleMantenimientoService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<Integer> create(
            @Valid @RequestBody DetalleMantenimientoRequestDTO dto) {

        Integer id = service.create(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(id);
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<DetalleMantenimiento>> findAll() {

        return ResponseEntity.ok(service.findAll());
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<DetalleMantenimiento> findById(
            @PathVariable Integer id) {

        return ResponseEntity.ok(service.findById(id));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Void> update(
            @PathVariable Integer id,
            @Valid @RequestBody DetalleMantenimientoRequestDTO dto) {

        service.update(id, dto);

        return ResponseEntity.noContent().build();
    }

    // DELETE LOGICO
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Integer id) {

        service.delete(id);

        return ResponseEntity.noContent().build();
    }

    // REACTIVAR
    @PatchMapping("/{id}/reactivar")
    public ResponseEntity<Void> reactivar(
            @PathVariable Integer id) {

        service.reactivar(id);

        return ResponseEntity.noContent().build();
    }
}