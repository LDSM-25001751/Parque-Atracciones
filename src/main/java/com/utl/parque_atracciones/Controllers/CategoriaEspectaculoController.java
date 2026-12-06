package com.utl.parque_atracciones.Controllers;

import com.utl.parque_atracciones.Models.Categoria_Espectaculo;
import com.utl.parque_atracciones.Exceptions.RecursoNoEncontradoException;
import com.utl.parque_atracciones.Exceptions.ValidacionException;
import com.utl.parque_atracciones.Services.CategoriaEspectaculoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/categorias-espectaculo")
public class CategoriaEspectaculoController {

    private final CategoriaEspectaculoService service;

    public CategoriaEspectaculoController(CategoriaEspectaculoService service) {
        this.service = service;
    }

    // CREAR -> POST http://localhost:8080/api/categorias-espectaculo
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Categoria_Espectaculo req) {
        try {
            int idGenerado = service.crear(req);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(Map.of("idCategoriaEspectaculo", idGenerado));
        } catch (ValidacionException ex) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", ex.getMessage()));
        }
    }

    // LISTAR -> GET http://localhost:8080/api/categorias-espectaculo
    @GetMapping
    public ResponseEntity<List<Categoria_Espectaculo>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    // OBTENER POR ID -> GET http://localhost:8080/api/categorias-espectaculo/{id}
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable int id) {
        try {
            return ResponseEntity.ok(service.obtener(id));
        } catch (RecursoNoEncontradoException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", ex.getMessage()));
        }
    }

    // ACTUALIZAR -> PUT http://localhost:8080/api/categorias-espectaculo/{id}
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable int id, @RequestBody Categoria_Espectaculo req) {
        try {
            Categoria_Espectaculo actualizada = new Categoria_Espectaculo(
                    id,
                    req.nombre(),
                    req.descripcion(),
                    req.activo()
            );
            service.actualizar(actualizada);
            return ResponseEntity.ok(Map.of("mensaje", "Categoria de espectaculo actualizada correctamente"));
        } catch (RecursoNoEncontradoException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", ex.getMessage()));
        } catch (ValidacionException ex) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", ex.getMessage()));
        }
    }

    // ELIMINAR (BAJA LOGICA) -> DELETE http://localhost:8080/api/categorias-espectaculo/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable int id) {
        try {
            service.eliminar(id);
            return ResponseEntity.ok(Map.of("mensaje", "Categoria de espectaculo dada de baja correctamente"));
        } catch (RecursoNoEncontradoException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", ex.getMessage()));
        } catch (ValidacionException ex) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", ex.getMessage()));
        }
    }

    // REACTIVAR -> PATCH http://localhost:8080/api/categorias-espectaculo/{id}/reactivar
    @PatchMapping("/{id}/reactivar")
    public ResponseEntity<?> reactivar(@PathVariable int id) {
        try {
            service.reactivar(id);
            return ResponseEntity.ok(Map.of("mensaje", "Categoria de espectaculo reactivada correctamente"));
        } catch (RecursoNoEncontradoException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", ex.getMessage()));
        } catch (ValidacionException ex) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", ex.getMessage()));
        }
    }
}