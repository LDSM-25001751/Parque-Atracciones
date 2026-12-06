package com.utl.parque_atracciones.Controllers;

import com.utl.parque_atracciones.DTOs.VisitanteDTO;
import com.utl.parque_atracciones.Services.VisitanteService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/visitantes")
public class VisitanteController {

    private final VisitanteService service;

    public VisitanteController(VisitanteService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<VisitanteDTO> crear(@Valid @RequestBody VisitanteDTO dto) {
        VisitanteDTO creado = service.crear(dto);
        return ResponseEntity.created(URI.create("/api/visitantes/" + creado.idVisitante())).body(creado);
    }

    @GetMapping
    public List<VisitanteDTO> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public VisitanteDTO obtener(@PathVariable int id) { return service.obtener(id); }

    @PutMapping("/{id}")
    public VisitanteDTO actualizar(@PathVariable int id, @Valid @RequestBody VisitanteDTO dto) {
        return service.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")                // baja lógica
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/reactivar")
    public VisitanteDTO reactivar(@PathVariable int id) { return service.reactivar(id); }
}
