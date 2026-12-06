package com.utl.parque_atracciones.Controllers;

import com.utl.parque_atracciones.DTOs.EmpleadoDTO;
import com.utl.parque_atracciones.Services.EmpleadoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController {

    private final EmpleadoService service;

    public EmpleadoController(EmpleadoService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<EmpleadoDTO> crear(@Valid @RequestBody EmpleadoDTO dto) {
        EmpleadoDTO creado = service.crear(dto);
        return ResponseEntity.created(URI.create("/api/empleados/" + creado.idEmpleado())).body(creado);
    }

    @GetMapping
    public List<EmpleadoDTO> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public EmpleadoDTO obtener(@PathVariable int id) { return service.obtener(id); }

    @PutMapping("/{id}")
    public EmpleadoDTO actualizar(@PathVariable int id, @Valid @RequestBody EmpleadoDTO dto) {
        return service.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")                // baja lógica
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/reactivar")
    public EmpleadoDTO reactivar(@PathVariable int id) { return service.reactivar(id); }
}
