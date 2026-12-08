package com.utl.parque_atracciones.Services;

import com.utl.parque_atracciones.DTOs.MantenimientoEquipoRequestDTO;
import com.utl.parque_atracciones.Exceptions.RecursoNoEncontradoException;
import com.utl.parque_atracciones.Models.MantenimientoEquipo;
import com.utl.parque_atracciones.Repositories.MantenimientoEquipoRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MantenimientoEquipoService {

    private final MantenimientoEquipoRepository repository;

    public MantenimientoEquipoService(
            MantenimientoEquipoRepository repository) {

        this.repository = repository;
    }

    public void create(
            Integer idMantenimiento,
            MantenimientoEquipoRequestDTO dto) {

        MantenimientoEquipo asignacion = new MantenimientoEquipo(
                idMantenimiento,
                dto.idEquipo(),
                null,
                null,
                dto.fechaAsignacion(),
                dto.observaciones(),
                true
        );

        repository.create(asignacion);
    }

    public void update(
            Integer idMantenimiento,
            Integer idEquipo,
            MantenimientoEquipoRequestDTO dto) {

        buscarPorId(idMantenimiento, idEquipo);

        MantenimientoEquipo asignacion = new MantenimientoEquipo(
                idMantenimiento,
                idEquipo,
                null,
                null,
                dto.fechaAsignacion(),
                dto.observaciones(),
                true
        );

        repository.update(idMantenimiento, asignacion);
    }

    public List<MantenimientoEquipo> getAll() {
        return repository.getAll();
    }

    public MantenimientoEquipo getById(
            Integer idMantenimiento,
            Integer idEquipo) {

        return buscarPorId(idMantenimiento, idEquipo);
    }

    public void delete(Integer idMantenimiento, Integer idEquipo) {

        buscarPorId(idMantenimiento, idEquipo);

        repository.delete(idMantenimiento, idEquipo);
    }

    public void reactivar(Integer idMantenimiento, Integer idEquipo) {

        repository.reactivar(idMantenimiento, idEquipo);
    }

    private MantenimientoEquipo buscarPorId(
            Integer idMantenimiento,
            Integer idEquipo) {

        MantenimientoEquipo asignacion = repository.getById(
                idMantenimiento,
                idEquipo
        );

        if (asignacion == null) {
            throw new RecursoNoEncontradoException(
                    "No se encontró la asignación del equipo "
                            + idEquipo
                            + " al mantenimiento "
                            + idMantenimiento
            );
        }

        return asignacion;
    }
}
