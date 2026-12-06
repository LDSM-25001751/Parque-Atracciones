package com.utl.parque_atracciones.Controllers;

import com.utl.parque_atracciones.DTOs.TipoReporteDTO;
import com.utl.parque_atracciones.Services.TipoReporteService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/tipos-reporte")
public class TipoReporteController {

    private final TipoReporteService service;

    public TipoReporteController(TipoReporteService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<TipoReporteDTO> crear(@Valid @RequestBody TipoReporteDTO dto) {
        TipoReporteDTO creado = service.crear(dto);
        return ResponseEntity.created(URI.create("/api/tipos-reporte/" + creado.idTipoReporte())).body(creado);
    }

    @GetMapping
    public List<TipoReporteDTO> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public TipoReporteDTO obtener(@PathVariable int id) { return service.obtener(id); }

    @PutMapping("/{id}")
    public TipoReporteDTO actualizar(@PathVariable int id, @Valid @RequestBody TipoReporteDTO dto) {
        return service.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")                // baja lógica
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/reactivar")
    public TipoReporteDTO reactivar(@PathVariable int id) { return service.reactivar(id); }
}