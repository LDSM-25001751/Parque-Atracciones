package com.utl.parque_atracciones.Controllers;

import com.utl.parque_atracciones.DTOs.DetalleVentaDTO;
import com.utl.parque_atracciones.Services.DetalleVentaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

// Manejo del CRUD mediante HTTP de cada renglón de una venta (producto, cantidad,
// precio y subtotal), en la ruta /api/ventas/{idVenta}/detalles.
// POST crea, GET lista o consulta uno, PUT actualiza, DELETE hace baja lógica

@RestController
@RequestMapping("/api/ventas/{idVenta}/detalles")
public class DetalleVentaController {

    private final DetalleVentaService service;

    public DetalleVentaController(DetalleVentaService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<DetalleVentaDTO> crear(@PathVariable int idVenta,
                                                 @Valid @RequestBody DetalleVentaDTO dto) {
        DetalleVentaDTO creado = service.crear(idVenta, dto);
        return ResponseEntity
                .created(URI.create("/api/ventas/" + idVenta + "/detalles/" + creado.idDetalleVenta()))
                .body(creado);
    }

    @GetMapping
    public List<DetalleVentaDTO> listar(@PathVariable int idVenta) { return service.listar(idVenta); }

    @GetMapping("/{idDetalle}")
    public DetalleVentaDTO obtener(@PathVariable int idVenta, @PathVariable int idDetalle) {
        return service.obtener(idVenta, idDetalle);
    }

    // Solo cambia la cantidad
    @PutMapping("/{idDetalle}")
    public DetalleVentaDTO actualizar(@PathVariable int idVenta, @PathVariable int idDetalle,
                                      @Valid @RequestBody DetalleVentaDTO dto) {
        return service.actualizar(idVenta, idDetalle, dto);
    }

    @DeleteMapping("/{idDetalle}")         // baja lógica: regresa el stock
    public ResponseEntity<Void> eliminar(@PathVariable int idVenta, @PathVariable int idDetalle) {
        service.eliminar(idVenta, idDetalle);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{idDetalle}/reactivar")
    public DetalleVentaDTO reactivar(@PathVariable int idVenta, @PathVariable int idDetalle) {
        return service.reactivar(idVenta, idDetalle);
    }
}
