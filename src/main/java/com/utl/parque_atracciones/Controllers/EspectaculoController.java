package com.utl.parque_atracciones.Controllers;

import com.utl.parque_atracciones.Models.Espectaculo;
import com.utl.parque_atracciones.Exceptions.RecursoNoEncontradoException;
import com.utl.parque_atracciones.Exceptions.ValidacionException;
import com.utl.parque_atracciones.Services.EspectaculoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/espectaculos")
public class EspectaculoController {

    private final EspectaculoService service;

    public EspectaculoController(EspectaculoService service) {
        this.service = service;
    }

    // CREAR -> POST http://localhost:8080/api/espectaculos
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Espectaculo req) {
        try {
            int idGenerado = service.crear(req);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(Map.of("idEspectaculo", idGenerado));
        } catch (ValidacionException ex) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", ex.getMessage()));
        }
    }

    // LISTAR -> GET http://localhost:8080/api/espectaculos
    @GetMapping
    public ResponseEntity<List<Espectaculo>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    // OBTENER POR ID -> GET http://localhost:8080/api/espectaculos/{id}
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable int id) {
        try {
            return ResponseEntity.ok(service.obtener(id));
        } catch (RecursoNoEncontradoException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", ex.getMessage()));
        }
    }

    // ACTUALIZAR -> PUT http://localhost:8080/api/espectaculos/{id}
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable int id, @RequestBody Espectaculo req) {
        try {
            Espectaculo actualizado = new Espectaculo(
                    id,
                    req.idCategoriaEspectaculo(),
                    req.nombre(),
                    req.descripcion(),
                    req.duracionMin(),
                    req.zona(),
                    req.horaInicio(),
                    req.activo()
            );
            service.actualizar(actualizado);
            return ResponseEntity.ok(Map.of("mensaje", "Espectaculo actualizado correctamente"));
        } catch (RecursoNoEncontradoException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", ex.getMessage()));
        } catch (ValidacionException ex) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", ex.getMessage()));
        }
    }

    // ELIMINAR (BAJA LOGICA) -> DELETE http://localhost:8080/api/espectaculos/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable int id) {
        try {
            service.eliminar(id);
            return ResponseEntity.ok(Map.of("mensaje", "Espectaculo dado de baja correctamente"));
        } catch (RecursoNoEncontradoException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", ex.getMessage()));
        } catch (ValidacionException ex) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", ex.getMessage()));
        }
    }

    // REACTIVAR -> PATCH http://localhost:8080/api/espectaculos/{id}/reactivar
    @PatchMapping("/{id}/reactivar")
    public ResponseEntity<?> reactivar(@PathVariable int id) {
        try {
            service.reactivar(id);
            return ResponseEntity.ok(Map.of("mensaje", "Espectaculo reactivado correctamente"));
        } catch (RecursoNoEncontradoException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", ex.getMessage()));
        } catch (ValidacionException ex) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", ex.getMessage()));
        }
    }
}
