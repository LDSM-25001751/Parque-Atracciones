package com.utl.parque_atracciones.Controllers;

import com.utl.parque_atracciones.DTOs.ProductoDTO;
import com.utl.parque_atracciones.Services.ProductoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

// Manejo del CRUD mediante HTTP de un artículo del catálogo general del parque,
// con su categoría y un precio base, en la ruta /api/productos.
// POST crea, GET lista o consulta uno, PUT actualiza, DELETE hace baja lógica.

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<ProductoDTO> crear(@Valid @RequestBody ProductoDTO dto) {
        ProductoDTO creado = service.crear(dto);
        return ResponseEntity.created(URI.create("/api/productos/" + creado.idProducto())).body(creado);
    }

    @GetMapping
    public List<ProductoDTO> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public ProductoDTO obtener(@PathVariable int id) { return service.obtener(id); }

    @PutMapping("/{id}")
    public ProductoDTO actualizar(@PathVariable int id, @Valid @RequestBody ProductoDTO dto) {
        return service.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")                // baja lógica
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/reactivar")
    public ProductoDTO reactivar(@PathVariable int id) { return service.reactivar(id); }
}
