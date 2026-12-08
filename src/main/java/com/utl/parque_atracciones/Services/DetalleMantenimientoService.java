package com.utl.parque_atracciones.Services;

import com.utl.parque_atracciones.DTOs.DetalleMantenimientoRequestDTO;
import com.utl.parque_atracciones.Exceptions.RecursoNoEncontradoException;
import com.utl.parque_atracciones.Models.DetalleMantenimiento;
import com.utl.parque_atracciones.Repositories.DetalleMantenimientoRepository;

import org.springframework.stereotype.Service;

import java.util.List;

//El servicio convierte el DTO al modelo y comprueba que el detalle exista antes de actualizarlo o eliminarlo
@Service
public class DetalleMantenimientoService {

    private final DetalleMantenimientoRepository repository;

    public DetalleMantenimientoService(
            DetalleMantenimientoRepository repository) {
        this.repository = repository;
    }

    // CONVERTIR DTO A MODELO
    private DetalleMantenimiento convertirModelo(
            DetalleMantenimientoRequestDTO dto) {

        return new DetalleMantenimiento(
                null,
                dto.idMantenimiento(),
                dto.idAtraccion(),
                dto.descripcionTrabajo(),
                dto.costo(),
                true
        );
    }

    // CREATE
    public Integer create(DetalleMantenimientoRequestDTO dto) {

        DetalleMantenimiento detalle = convertirModelo(dto);

        return repository.create(detalle);
    }

    // GET ALL
    public List<DetalleMantenimiento> findAll() {

        return repository.findAll();
    }

    // GET BY ID
    public DetalleMantenimiento findById(Integer id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RecursoNoEncontradoException(
                                "Detalle de mantenimiento no encontrado con id: " + id
                        )
                );
    }

    // UPDATE
    public void update(
            Integer id,
            DetalleMantenimientoRequestDTO dto) {

        findById(id);

        DetalleMantenimiento detalle = convertirModelo(dto);

        repository.update(id, detalle);
    }

    // DELETE LOGICO
    public void delete(Integer id) {

        findById(id);

        repository.delete(id);
    }

    // REACTIVAR
    public void reactivar(Integer id) {

        repository.reactivar(id);
    }
}
