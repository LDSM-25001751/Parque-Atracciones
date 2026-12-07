package com.utl.parque_atracciones.Controllers;

import com.utl.parque_atracciones.DTOs.EquipoEspectaculoEmpleadoDTO;
import com.utl.parque_atracciones.Services.EquipoEspectaculoEmpleadoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/equiposespectaculoempleados")
public class EquipoEspectaculoEmpleadoController {

    private final EquipoEspectaculoEmpleadoService service;

    public EquipoEspectaculoEmpleadoController(EquipoEspectaculoEmpleadoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<EquipoEspectaculoEmpleadoDTO> crear(@Valid @RequestBody EquipoEspectaculoEmpleadoDTO dto) {
        EquipoEspectaculoEmpleadoDTO creado = service.crear(dto);
        URI location = URI.create("/api/equiposespectaculoempleados/" + creado.idEquipoEspectaculo() + "/" + creado.idEmpleado());
        return ResponseEntity.created(location).body(creado);
    }

    @GetMapping
    public List<EquipoEspectaculoEmpleadoDTO> listar() { return service.listar(); }

    @GetMapping("/{idEquipoEspectaculo}/{idEmpleado}")
    public EquipoEspectaculoEmpleadoDTO obtener(
            @PathVariable int idEquipoEspectaculo,
            @PathVariable int idEmpleado) {
        return service.obtener(idEquipoEspectaculo, idEmpleado);
    }

    @PutMapping("/{idEquipoEspectaculo}/{idEmpleado}")
    public EquipoEspectaculoEmpleadoDTO actualizar(
            @PathVariable int idEquipoEspectaculo,
            @PathVariable int idEmpleado,
            @Valid @RequestBody EquipoEspectaculoEmpleadoDTO dto) {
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
    public EquipoEspectaculoEmpleadoDTO reactivar(
            @PathVariable int idEquipoEspectaculo,
            @PathVariable int idEmpleado) {
        return service.reactivar(idEquipoEspectaculo, idEmpleado);
    }
}