package com.utl.parque_atracciones.Controllers;

import com.utl.parque_atracciones.DTOs.LocalDTO;
import com.utl.parque_atracciones.Services.LocalService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

// Manejo del CRUD mediante HTTP de los establecimientos donde se llevan a cabo ventas (restaurante, tienda, snack,
// bebidas u otro), en la ruta /api/locales. POST crea, GET lista o consulta uno, PUT actualiza, DELETE hace baja lógica.

@RestController
@RequestMapping("/api/locales")
public class LocalController {

    private final LocalService service;

    public LocalController(LocalService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<LocalDTO> crear(@Valid @RequestBody LocalDTO dto) {
        LocalDTO creado = service.crear(dto);
        return ResponseEntity.created(URI.create("/api/locales/" + creado.idLocal())).body(creado);
    }

    @GetMapping
    public List<LocalDTO> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public LocalDTO obtener(@PathVariable int id) { return service.obtener(id); }

    @PutMapping("/{id}")
    public LocalDTO actualizar(@PathVariable int id, @Valid @RequestBody LocalDTO dto) {
        return service.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")                // baja lógica
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/reactivar")
    public LocalDTO reactivar(@PathVariable int id) { return service.reactivar(id); }
}