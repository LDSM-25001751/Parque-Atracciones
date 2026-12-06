package com.utl.parque_atracciones.Controllers;

import com.utl.parque_atracciones.DTOs.CargoDTO;
import com.utl.parque_atracciones.Services.CargoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/cargos")
public class CargoController {

    private final CargoService service;

    public CargoController(CargoService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<CargoDTO> crear(@Valid @RequestBody CargoDTO dto) {
        CargoDTO creado = service.crear(dto);
        return ResponseEntity.created(URI.create("/api/cargos/" + creado.idCargo())).body(creado);
    }

    @GetMapping
    public List<CargoDTO> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public CargoDTO obtener(@PathVariable int id) { return service.obtener(id); }

    @PutMapping("/{id}")
    public CargoDTO actualizar(@PathVariable int id, @Valid @RequestBody CargoDTO dto) {
        return service.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")                // baja lógica
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/reactivar")
    public CargoDTO reactivar(@PathVariable int id) { return service.reactivar(id); }
}