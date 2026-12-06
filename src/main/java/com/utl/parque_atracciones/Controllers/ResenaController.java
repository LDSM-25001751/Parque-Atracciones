package com.utl.parque_atracciones.Controllers;

import com.utl.parque_atracciones.DTOs.ResenaDTO;
import com.utl.parque_atracciones.Services.ResenaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/resenas")
public class ResenaController {

    private final ResenaService service;

    public ResenaController(ResenaService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<ResenaDTO> crear(@Valid @RequestBody ResenaDTO dto) {
        ResenaDTO creada = service.crear(dto);
        return ResponseEntity.created(URI.create("/api/resenas/" + creada.idResena())).body(creada);
    }

    @GetMapping
    public List<ResenaDTO> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public ResenaDTO obtener(@PathVariable int id) { return service.obtener(id); }

    @PutMapping("/{id}")
    public ResenaDTO actualizar(@PathVariable int id, @Valid @RequestBody ResenaDTO dto) {
        return service.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")                // baja lógica
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}