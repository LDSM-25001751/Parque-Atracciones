package com.utl.parque_atracciones.Controllers;

import com.utl.parque_atracciones.DTOs.AjusteStockDTO;
import com.utl.parque_atracciones.DTOs.LocalProductoDTO;
import com.utl.parque_atracciones.Services.LocalProductoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

// Manejo del CRUD mediante HTTP de la relación entre un local y un producto: qué productos vende cada local,
// con su precio y stock, en la ruta /api/locales/{idLocal}/productos. POST crea, GET lista o consulta uno,
// PUT actualiza, DELETE hace baja lógica.

@RestController
@RequestMapping("/api/locales/{idLocal}/productos")
public class LocalProductoController {

    private final LocalProductoService service;

    public LocalProductoController(LocalProductoService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<LocalProductoDTO> crear(@PathVariable int idLocal,
                                                  @Valid @RequestBody LocalProductoDTO dto) {
        LocalProductoDTO creado = service.crear(idLocal, dto);
        return ResponseEntity
                .created(URI.create("/api/locales/" + idLocal + "/productos/" + creado.idProducto()))
                .body(creado);
    }

    @GetMapping
    public List<LocalProductoDTO> listar(@PathVariable int idLocal) { return service.listar(idLocal); }

    @GetMapping("/{idProducto}")
    public LocalProductoDTO obtener(@PathVariable int idLocal, @PathVariable int idProducto) {
        return service.obtener(idLocal, idProducto);
    }

    // Cambia el precio del producto en este local
    @PutMapping("/{idProducto}")
    public LocalProductoDTO actualizar(@PathVariable int idLocal, @PathVariable int idProducto,
                                       @Valid @RequestBody LocalProductoDTO dto) {
        return service.actualizar(idLocal, idProducto, dto);
    }

    // Entrada (+) o salida (-) manual de mercancía
    @PatchMapping("/{idProducto}/stock")
    public LocalProductoDTO ajustarStock(@PathVariable int idLocal, @PathVariable int idProducto,
                                         @Valid @RequestBody AjusteStockDTO dto) {
        return service.ajustarStock(idLocal, idProducto, dto);
    }

    @DeleteMapping("/{idProducto}")        // baja lógica
    public ResponseEntity<Void> eliminar(@PathVariable int idLocal, @PathVariable int idProducto) {
        service.eliminar(idLocal, idProducto);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{idProducto}/reactivar")
    public LocalProductoDTO reactivar(@PathVariable int idLocal, @PathVariable int idProducto) {
        return service.reactivar(idLocal, idProducto);
    }
}

