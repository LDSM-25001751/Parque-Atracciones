package com.utl.parque_atracciones.Controllers;

import com.utl.parque_atracciones.DTOs.MantenimientoEstadoDTO;
import com.utl.parque_atracciones.DTOs.MantenimientoRequestDTO;
import com.utl.parque_atracciones.Models.Mantenimiento;
import com.utl.parque_atracciones.Services.MantenimientoService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mantenimientos")
public class MantenimientoController {

    private final MantenimientoService service;

    public MantenimientoController(MantenimientoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Integer> create(
            @Valid @RequestBody MantenimientoRequestDTO dto) {

        Integer id = service.create(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> update(
            @PathVariable Integer id,
            @Valid @RequestBody MantenimientoRequestDTO dto) {

        service.update(id, dto);

        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<Mantenimiento>> getAll() {

        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Mantenimiento> getById(
            @PathVariable Integer id) {

        return ResponseEntity.ok(service.getById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Integer id) {

        service.delete(id);

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/reactivar")
    public ResponseEntity<Void> reactivar(
            @PathVariable Integer id) {

        service.reactivar(id);

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<Void> cambiarEstado(
            @PathVariable Integer id,
            @Valid @RequestBody MantenimientoEstadoDTO dto) {

        service.cambiarEstado(id, dto.estado());

        return ResponseEntity.noContent().build();
    }
}
