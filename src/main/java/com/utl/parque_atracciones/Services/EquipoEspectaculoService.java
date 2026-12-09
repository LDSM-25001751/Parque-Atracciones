package com.utl.parque_atracciones.Services;

import com.utl.parque_atracciones.DTOs.EquipoEspectaculoDTO;
import com.utl.parque_atracciones.Exceptions.RecursoNoEncontradoException;
import com.utl.parque_atracciones.Models.EquipoEspectaculo;
import com.utl.parque_atracciones.Repositories.EquipoEspectaculoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipoEspectaculoService {

    private final EquipoEspectaculoRepository repo;

    public EquipoEspectaculoService(EquipoEspectaculoRepository repo) {
        this.repo = repo;
    }

    public EquipoEspectaculoDTO crear(EquipoEspectaculoDTO dto) {
        // el SP valida que el espectaculo exista y este activo, que el nombre no este vacio ni exceda 80 chars y que no haya duplicados
        int id = repo.crear(aModelo(null, dto));
        return obtener(id);
    }

    public List<EquipoEspectaculoDTO> listar() {
        return repo.listar().stream().map(this::aDTO).toList();
    }

    public EquipoEspectaculoDTO obtener(int id) {
        return repo.buscarPorId(id).map(this::aDTO).orElseThrow(() ->
                new RecursoNoEncontradoException("No existe el equipo de espectaculo con id " + id));
    }

    public EquipoEspectaculoDTO actualizar(int id, EquipoEspectaculoDTO dto) {
        obtener(id);                          // falla si no existe o esta dado de baja
        repo.actualizar(aModelo(id, dto));    // se actualizan espectaculo y nombre
        return obtener(id);
    }

    public void eliminar(int id) {
        obtener(id);
        repo.eliminar(id);                    // el SP valida que el equipo exista y este activo antes de darlo de baja
    }

    public EquipoEspectaculoDTO reactivar(int id) {
        repo.reactivar(id);                   // el SP valida que el equipo exista y este inactivo
        return obtener(id);
    }

    private EquipoEspectaculo aModelo(Integer id, EquipoEspectaculoDTO d) {
        return new EquipoEspectaculo(
                id,
                d.idEspectaculo(),
                d.nombre(),
                d.activo()
        );
    }

    private EquipoEspectaculoDTO aDTO(EquipoEspectaculo e) {
        return new EquipoEspectaculoDTO(
                e.idEquipoEspectaculo(),
                e.idEspectaculo(),
                e.nombre(),
                e.activo()
        );
    }
}