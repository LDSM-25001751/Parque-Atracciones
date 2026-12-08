package com.utl.parque_atracciones.Services;

import com.utl.parque_atracciones.DTOs.MantenimientoRequestDTO;
import com.utl.parque_atracciones.Models.Mantenimiento;
import com.utl.parque_atracciones.Repositories.MantenimientoRepository;
import com.utl.parque_atracciones.Exceptions.RecursoNoEncontradoException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MantenimientoService {

    private final MantenimientoRepository repository;

    public MantenimientoService(MantenimientoRepository repository) {
        this.repository = repository;
    }

    public Integer create(MantenimientoRequestDTO dto) {

        Mantenimiento mantenimiento = new Mantenimiento(
                null,
                dto.idReporte(),
                dto.tipo(),
                dto.fechaProgramada(),
                null,
                null,
                "PENDIENTE",
                dto.observaciones(),
                true
        );

        return repository.create(mantenimiento);
    }

    public void update(Integer id, MantenimientoRequestDTO dto) {

        buscarPorId(id);

        Mantenimiento mantenimiento = new Mantenimiento(
                id,
                dto.idReporte(),
                dto.tipo(),
                dto.fechaProgramada(),
                null,
                null,
                null,
                dto.observaciones(),
                true
        );

        repository.update(id, mantenimiento);
    }

    public List<Mantenimiento> getAll() {
        return repository.getAll();
    }

    public Mantenimiento getById(Integer id) {
        return buscarPorId(id);
    }

    public void delete(Integer id) {
        buscarPorId(id);
        repository.delete(id);
    }

    public void reactivar(Integer id) {
        repository.reactivar(id);
    }

    public void cambiarEstado(Integer id, String estado) {
        buscarPorId(id);
        repository.cambiarEstado(id, estado);
    }

    private Mantenimiento buscarPorId(Integer id) {

        Mantenimiento mantenimiento = repository.getById(id);

        if (mantenimiento == null) {
            throw new RecursoNoEncontradoException(
                    "No se encontró el mantenimiento con ID: " + id
            );
        }

        return mantenimiento;
    }
}
