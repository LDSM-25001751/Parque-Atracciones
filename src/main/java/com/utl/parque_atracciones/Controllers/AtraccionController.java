package com.utl.parque_atracciones.Controllers;

import com.utl.parque_atracciones.DTOs.AtraccionRequestDTO;
import com.utl.parque_atracciones.Models.Atraccion;
import com.utl.parque_atracciones.Services.AtraccionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/atracciones")
public class AtraccionController {

    private final AtraccionService service;

    public AtraccionController(AtraccionService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<Integer> create(@Valid @RequestBody AtraccionRequestDTO dto) {
        Integer id = service.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(id);
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<Atraccion>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Atraccion> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(service.findById(id));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable Integer id, @Valid @RequestBody AtraccionRequestDTO dto) {
        service.update(id, dto);
        return ResponseEntity.noContent().build();
    }

    // DELETE LOGICO
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
