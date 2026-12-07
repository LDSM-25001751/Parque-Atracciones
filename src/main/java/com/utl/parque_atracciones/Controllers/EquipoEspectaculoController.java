package com.utl.parque_atracciones.Controllers;

import com.utl.parque_atracciones.DTOs.Equipo_EspectaculoDTO;
import com.utl.parque_atracciones.Services.EquipoEspectaculoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/equipos-espectaculo")
public class EquipoEspectaculoController {

    private final EquipoEspectaculoService service;

    public EquipoEspectaculoController(EquipoEspectaculoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Equipo_EspectaculoDTO> crear(@Valid @RequestBody Equipo_EspectaculoDTO dto) {
        Equipo_EspectaculoDTO creado = service.crear(dto);
        return ResponseEntity.created(URI.create("/api/equipos-espectaculo/" + creado.idEquipoEspectaculo())).body(creado);
    }

    @GetMapping
    public List<Equipo_EspectaculoDTO> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public Equipo_EspectaculoDTO obtener(@PathVariable int id) { return service.obtener(id); }

    @PutMapping("/{id}")
    public Equipo_EspectaculoDTO actualizar(@PathVariable int id, @Valid @RequestBody Equipo_EspectaculoDTO dto) {
        return service.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")              // baja lógica
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/reactivar")
    public Equipo_EspectaculoDTO reactivar(@PathVariable int id) { return service.reactivar(id); }
}