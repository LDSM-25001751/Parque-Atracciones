
package com.utl.parque_atracciones.Controllers;

import com.utl.parque_atracciones.DTOs.PersonaDTO;
import com.utl.parque_atracciones.Services.PersonaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/personas")
public class PersonaController {

    private final PersonaService service;

    public PersonaController(PersonaService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<PersonaDTO> crear(@Valid @RequestBody PersonaDTO dto) {
        PersonaDTO creada = service.crear(dto);
        return ResponseEntity.created(URI.create("/api/personas/" + creada.idPersona())).body(creada);
    }

    @GetMapping
    public List<PersonaDTO> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public PersonaDTO obtener(@PathVariable int id) { return service.obtener(id); }

    @PutMapping("/{id}")
    public PersonaDTO actualizar(@PathVariable int id, @Valid @RequestBody PersonaDTO dto) {
        return service.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")                // baja lógica
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/reactivar")
    public PersonaDTO reactivar(@PathVariable int id) { return service.reactivar(id); }
}