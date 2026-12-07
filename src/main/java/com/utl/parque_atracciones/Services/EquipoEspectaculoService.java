package com.utl.parque_atracciones.Services;

import com.utl.parque_atracciones.DTOs.Equipo_EspectaculoDTO;
import com.utl.parque_atracciones.Exceptions.RecursoNoEncontradoException;
import com.utl.parque_atracciones.Models.Equipo_Espectaculo;
import com.utl.parque_atracciones.Repositories.EquipoEspectaculoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipoEspectaculoService {

    private final EquipoEspectaculoRepository repo;

    public EquipoEspectaculoService(EquipoEspectaculoRepository repo) {
        this.repo = repo;
    }

    public Equipo_EspectaculoDTO crear(Equipo_EspectaculoDTO dto) {
        // el SP valida que el espectaculo exista y este activo, que el nombre no este vacio ni exceda 80 chars y que no haya duplicados
        int id = repo.crear(aModelo(null, dto));
        return obtener(id);
    }

    public List<Equipo_EspectaculoDTO> listar() {
        return repo.listar().stream().map(this::aDTO).toList();
    }

    public Equipo_EspectaculoDTO obtener(int id) {
        return repo.buscarPorId(id).map(this::aDTO).orElseThrow(() ->
                new RecursoNoEncontradoException("No existe el equipo de espectaculo con id " + id));
    }

    public Equipo_EspectaculoDTO actualizar(int id, Equipo_EspectaculoDTO dto) {
        obtener(id);                          // falla si no existe o esta dado de baja
        repo.actualizar(aModelo(id, dto));    // se actualizan espectaculo y nombre
        return obtener(id);
    }

    public void eliminar(int id) {
        obtener(id);
        repo.eliminar(id);                    // el SP valida que el equipo exista y este activo antes de darlo de baja
    }

    public Equipo_EspectaculoDTO reactivar(int id) {
        repo.reactivar(id);                   // el SP valida que el equipo exista y este inactivo
        return obtener(id);
    }

    private Equipo_Espectaculo aModelo(Integer id, Equipo_EspectaculoDTO d) {
        return new Equipo_Espectaculo(
                id,
                d.idEspectaculo(),
                d.nombre(),
                d.activo()
        );
    }

    private Equipo_EspectaculoDTO aDTO(Equipo_Espectaculo e) {
        return new Equipo_EspectaculoDTO(
                e.idEquipoEspectaculo(),
                e.idEspectaculo(),
                e.nombre(),
                e.activo()
        );
    }
}