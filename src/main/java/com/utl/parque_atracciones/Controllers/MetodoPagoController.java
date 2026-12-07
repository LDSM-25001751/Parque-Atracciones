package com.utl.parque_atracciones.Controllers;

import com.utl.parque_atracciones.DTOs.MetodoPagoDTO;
import com.utl.parque_atracciones.Services.MetodoPagoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

// Manejo del CRUD mediante HTTP de la forma de pago (efectivo, tarjeta, transferencia, etc.), en la ruta /api/metodos-pago.
// POST crea, GET lista o consulta uno, PUT actualiza, DELETE hace baja lógica.

@RestController
@RequestMapping("/api/metodos-pago")
public class MetodoPagoController {

    private final MetodoPagoService service;

    public MetodoPagoController(MetodoPagoService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<MetodoPagoDTO> crear(@Valid @RequestBody MetodoPagoDTO dto) {
        MetodoPagoDTO creado = service.crear(dto);
        return ResponseEntity.created(URI.create("/api/metodos-pago/" + creado.idMetodoPago())).body(creado);
    }

    @GetMapping
    public List<MetodoPagoDTO> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public MetodoPagoDTO obtener(@PathVariable int id) { return service.obtener(id); }

    @PutMapping("/{id}")
    public MetodoPagoDTO actualizar(@PathVariable int id, @Valid @RequestBody MetodoPagoDTO dto) {
        return service.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")                // baja lógica
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/reactivar")
    public MetodoPagoDTO reactivar(@PathVariable int id) { return service.reactivar(id); }
}

