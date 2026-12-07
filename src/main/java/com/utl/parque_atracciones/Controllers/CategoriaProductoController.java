package com.utl.parque_atracciones.Controllers;

import com.utl.parque_atracciones.DTOs.CategoriaProductoDTO;
import com.utl.parque_atracciones.Services.CategoriaProductoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

// Manejo del CRUD mediante HTTP del grupo al que pertenece un producto
// (boleto, comida, bebida, souvenir, etc.), en la ruta /api/categorias-producto.
// POST crea, GET lista o consulta uno, PUT actualiza, DELETE hace baja lógica.

@RestController
@RequestMapping("/api/categorias-producto")
public class CategoriaProductoController {

    private final CategoriaProductoService service;

    public CategoriaProductoController(CategoriaProductoService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<CategoriaProductoDTO> crear(@Valid @RequestBody CategoriaProductoDTO dto) {
        CategoriaProductoDTO creado = service.crear(dto);
        return ResponseEntity.created(URI.create("/api/categorias-producto/" + creado.idCategoriaProducto())).body(creado);
    }

    @GetMapping
    public List<CategoriaProductoDTO> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public CategoriaProductoDTO obtener(@PathVariable int id) {
        return service.obtener(id);
    }

    @PutMapping("/{id}")
    public CategoriaProductoDTO actualizar(@PathVariable int id, @Valid @RequestBody CategoriaProductoDTO dto) {
        return service.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")                // baja lógica
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/reactivar")
    public CategoriaProductoDTO reactivar(@PathVariable int id) {
        return service.reactivar(id);
    }
}
