package com.utl.parque_atracciones.Controllers;

import com.utl.parque_atracciones.DTOs.ReporteDTO;
import com.utl.parque_atracciones.Services.ReporteService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/reportes")
public class ReporteController {

    private final ReporteService service;

    public ReporteController(ReporteService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<ReporteDTO> crear(@Valid @RequestBody ReporteDTO dto) {
        ReporteDTO creado = service.crear(dto);
        return ResponseEntity.created(URI.create("/api/reportes/" + creado.idReporte())).body(creado);
    }

    @GetMapping
    public List<ReporteDTO> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public ReporteDTO obtener(@PathVariable int id) { return service.obtener(id); }

    @PutMapping("/{id}")
    public ReporteDTO actualizar(@PathVariable int id, @Valid @RequestBody ReporteDTO dto) {
        return service.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")                // baja lógica
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}