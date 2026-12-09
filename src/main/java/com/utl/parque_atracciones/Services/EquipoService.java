
package com.utl.parque_atracciones.Services;

import com.utl.parque_atracciones.DTOs.EquipoRequestDTO;
import com.utl.parque_atracciones.Exceptions.RecursoNoEncontradoException;
import com.utl.parque_atracciones.Models.Equipo;
import com.utl.parque_atracciones.Repositories.EquipoRepository;

import org.springframework.stereotype.Service;

import java.util.List;

// Coordina las operaciones. Aquí convertimos el DTO en el modelo
// y verificamos que el equipo exista antes de modificarlo o eliminarlo
@Service
public class EquipoService {

    private final EquipoRepository repository;

    public EquipoService(EquipoRepository repository) {
        this.repository = repository;
    }

    // CONVERTIR DTO A MODELO
    private Equipo convertirModelo(EquipoRequestDTO dto) {

        return new Equipo(
                null,
                dto.idAtraccion(),
                dto.nombre(),
                dto.descripcion(),
                true
        );
    }

    // CREATE
    public Integer create(EquipoRequestDTO dto) {

        Equipo equipo = convertirModelo(dto);

        return repository.create(equipo);
    }

    // GET ALL
    public List<Equipo> findAll() {

        return repository.findAll();
    }

    // GET BY ID
    public Equipo findById(Integer id) {

        return repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Equipo no encontrado con id: " + id)
                );
    }

    // UPDATE
    public void update(Integer id, EquipoRequestDTO dto) {

        findById(id);

        Equipo equipo = convertirModelo(dto);

        repository.update(id, equipo);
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
