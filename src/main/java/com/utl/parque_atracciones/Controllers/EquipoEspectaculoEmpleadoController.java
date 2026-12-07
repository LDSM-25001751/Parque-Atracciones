
package com.utl.parque_atracciones.Controllers;

import com.utl.parque_atracciones.DTOs.Equipo_Espectaculo_EmpleadoDTO;
import com.utl.parque_atracciones.Services.EquipoEspectaculoEmpleadoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/equipos-espectaculo-empleados")
public class EquipoEspectaculoEmpleadoController {

    private final EquipoEspectaculoEmpleadoService service;

    public EquipoEspectaculoEmpleadoController(EquipoEspectaculoEmpleadoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Equipo_Espectaculo_EmpleadoDTO> crear(@Valid @RequestBody Equipo_Espectaculo_EmpleadoDTO dto) {
        Equipo_Espectaculo_EmpleadoDTO creado = service.crear(dto);
        URI location = URI.create("/api/equipos-espectaculo-empleados/" + creado.idEquipoEspectaculo() + "/" + creado.idEmpleado());
        return ResponseEntity.created(location).body(creado);
    }

    @GetMapping
    public List<Equipo_Espectaculo_EmpleadoDTO> listar() { return service.listar(); }

    @GetMapping("/{idEquipoEspectaculo}/{idEmpleado}")
    public Equipo_Espectaculo_EmpleadoDTO obtener(
            @PathVariable int idEquipoEspectaculo,
            @PathVariable int idEmpleado) {
        return service.obtener(idEquipoEspectaculo, idEmpleado);
    }

    @PutMapping("/{idEquipoEspectaculo}/{idEmpleado}")
    public Equipo_Espectaculo_EmpleadoDTO actualizar(
            @PathVariable int idEquipoEspectaculo,
            @PathVariable int idEmpleado,
            @Valid @RequestBody Equipo_Espectaculo_EmpleadoDTO dto) {
        return service.actualizar(idEquipoEspectaculo, idEmpleado, dto);
    }

    @DeleteMapping("/{idEquipoEspectaculo}/{idEmpleado}")      // baja lógica
    public ResponseEntity<Void> eliminar(
            @PathVariable int idEquipoEspectaculo,
            @PathVariable int idEmpleado) {
        service.eliminar(idEquipoEspectaculo, idEmpleado);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{idEquipoEspectaculo}/{idEmpleado}/reactivar")
    public Equipo_Espectaculo_EmpleadoDTO reactivar(
            @PathVariable int idEquipoEspectaculo,
            @PathVariable int idEmpleado) {
        return service.reactivar(idEquipoEspectaculo, idEmpleado);
    }
}