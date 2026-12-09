package com.utl.parque_atracciones.Controllers;

import com.utl.parque_atracciones.DTOs.VentaDTO;
import com.utl.parque_atracciones.Services.VentaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

// Manejo del CRUD mediante HTTP de las ventas:en qué local se hizo, qué empleado la atendió, con qué método de pago
// y cuánto fue el total, en la ruta /api/ventas.  POST crea, GET lista o consulta uno,
// PUT actualiza, DELETE hace baja lógica.

@RestController
@RequestMapping("/api/ventas")
public class VentaController {

    private final VentaService service;

    public VentaController(VentaService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<VentaDTO> crear(@Valid @RequestBody VentaDTO dto) {
        VentaDTO creado = service.crear(dto);
        return ResponseEntity.created(URI.create("/api/ventas/" + creado.idVenta())).body(creado);
    }

    @GetMapping
    public List<VentaDTO> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public VentaDTO obtener(@PathVariable int id) { return service.obtener(id); }

    @PutMapping("/{id}")
    public VentaDTO actualizar(@PathVariable int id, @Valid @RequestBody VentaDTO dto) {
        return service.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")                // baja lógica
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/reactivar")
    public VentaDTO reactivar(@PathVariable int id) { return service.reactivar(id); }
}
