
package com.utl.parque_atracciones.Controllers;

import com.utl.parque_atracciones.DTOs.EquipoRequestDTO;
import com.utl.parque_atracciones.Models.Equipo;
import com.utl.parque_atracciones.Services.EquipoService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipos")
public class EquipoController {

    private final EquipoService service;

    public EquipoController(EquipoService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<Integer> create(
            @Valid @RequestBody EquipoRequestDTO dto) {

        Integer id = service.create(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(id);
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<Equipo>> findAll() {

        return ResponseEntity.ok(service.findAll());
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Equipo> findById(
            @PathVariable Integer id) {

        return ResponseEntity.ok(service.findById(id));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Void> update(
            @PathVariable Integer id,
            @Valid @RequestBody EquipoRequestDTO dto) {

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

