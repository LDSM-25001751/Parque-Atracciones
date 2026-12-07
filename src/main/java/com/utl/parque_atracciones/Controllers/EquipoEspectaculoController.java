package com.utl.parque_atracciones.Controllers;

import com.utl.parque_atracciones.DTOs.EquipoEspectaculoDTO;
import com.utl.parque_atracciones.Services.EquipoEspectaculoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/equiposespectaculo")
public class EquipoEspectaculoController {

    private final EquipoEspectaculoService service;

    public EquipoEspectaculoController(EquipoEspectaculoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<EquipoEspectaculoDTO> crear(@Valid @RequestBody EquipoEspectaculoDTO dto) {
        EquipoEspectaculoDTO creado = service.crear(dto);
        return ResponseEntity.created(URI.create("/api/equipos-espectaculo/" + creado.idEquipoEspectaculo())).body(creado);
    }

    @GetMapping
    public List<EquipoEspectaculoDTO> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public EquipoEspectaculoDTO obtener(@PathVariable int id) { return service.obtener(id); }

    @PutMapping("/{id}")
    public EquipoEspectaculoDTO actualizar(@PathVariable int id, @Valid @RequestBody EquipoEspectaculoDTO dto) {
        return service.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")              // baja lógica
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/reactivar")
    public EquipoEspectaculoDTO reactivar(@PathVariable int id) { return service.reactivar(id); }
}