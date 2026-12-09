package com.utl.parque_atracciones.Services;

import com.utl.parque_atracciones.DTOs.AtraccionRequestDTO;
import com.utl.parque_atracciones.Exceptions.RecursoNoEncontradoException;
import com.utl.parque_atracciones.Models.Atraccion;
import com.utl.parque_atracciones.Repositories.AtraccionRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AtraccionService {
    private final AtraccionRepository repository;

    public AtraccionService(AtraccionRepository repository) {
        this.repository = repository;
    }

    private Atraccion convertirModelo(AtraccionRequestDTO dto) {

        return new Atraccion(
                null,
                dto.nombre(),
                dto.descripcion(),
                dto.estaturaMinimaCm(),
                dto.capacidad(),
                dto.estado(),
                dto.fechaApertura(),
                true
        );
    }

    // CREATE
    public Integer create(AtraccionRequestDTO dto) {

        Atraccion atraccion = convertirModelo(dto);

        return repository.create(atraccion);
    }

    // GET ALL
    public List<Atraccion> findAll() {

        return repository.findAll();
    }

    // GET BY ID
    public Atraccion findById(Integer id) {

        return repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Atracción no encontrada"));
    }

    // UPDATE
    public void update(Integer id, AtraccionRequestDTO dto) {

        findById(id);

        Atraccion atraccion = convertirModelo(dto);

        repository.update(id, atraccion);
    }

    // DELETE
    public void delete(Integer id) {

        findById(id);

        repository.delete(id);
    }

}
