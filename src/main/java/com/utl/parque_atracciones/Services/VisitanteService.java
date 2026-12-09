package com.utl.parque_atracciones.Services;

import com.utl.parque_atracciones.DTOs.VisitanteDTO;
import com.utl.parque_atracciones.Exceptions.RecursoNoEncontradoException;
import com.utl.parque_atracciones.Models.Visitante;
import com.utl.parque_atracciones.Repositories.VisitanteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VisitanteService {

    private final VisitanteRepository repo;

    public VisitanteService(VisitanteRepository repo) { this.repo = repo; }

    public VisitanteDTO crear(VisitanteDTO dto) {
        int id = repo.crear(aModelo(null, dto));    // el SP valida que la persona exista y no sea ya visitante
        return obtener(id);
    }

    public List<VisitanteDTO> listar() {
        return repo.listar().stream().map(this::aDTO).toList();
    }

    public VisitanteDTO obtener(int id) {
        return repo.buscarPorId(id).map(this::aDTO).orElseThrow(() ->
                new RecursoNoEncontradoException("No existe el visitante con id " + id));
    }

    public VisitanteDTO actualizar(int id, VisitanteDTO dto) {
        obtener(id);                                // falla si no existe o está dado de baja
        repo.actualizar(aModelo(id, dto));          // solo se actualiza la estatura
        return obtener(id);
    }

    public void eliminar(int id) {
        obtener(id);
        repo.eliminar(id);                          // el SP valida que no tenga reseñas activas
    }

    public VisitanteDTO reactivar(int id) {
        repo.reactivar(id);                         // el SP valida que la persona esté activa
        return obtener(id);
    }

    private Visitante aModelo(Integer id, VisitanteDTO d) {
        return new Visitante(id, d.idPersona(), null, null, null, null, null, null, d.estaturaCm());
    }

    private VisitanteDTO aDTO(Visitante v) {
        return new VisitanteDTO(v.idVisitante(), v.idPersona(), v.nombre(), v.apellido1(),
                v.apellido2(), v.telefono(), v.correo(), v.fechaRegistro(), v.estaturaCm());
    }
}
