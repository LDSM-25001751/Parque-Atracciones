
package com.utl.parque_atracciones.Services;

import com.utl.parque_atracciones.DTOs.ResenaDTO;
import com.utl.parque_atracciones.Exceptions.RecursoNoEncontradoException;
import com.utl.parque_atracciones.Exceptions.ValidacionException;
import com.utl.parque_atracciones.Models.Resena;
import com.utl.parque_atracciones.Repositories.ResenaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResenaService {

    private final ResenaRepository repo;

    public ResenaService(ResenaRepository repo) { this.repo = repo; }

    public ResenaDTO crear(ResenaDTO dto) {
        validarObjetivo(dto);
        // el SP valida que el visitante, la atracción o el local existan
        int id = repo.crear(aModelo(null, dto));
        return obtener(id);
    }

    public List<ResenaDTO> listar() {
        return repo.listar().stream().map(this::aDTO).toList();
    }

    public ResenaDTO obtener(int id) {
        return repo.buscarPorId(id).map(this::aDTO).orElseThrow(() ->
                new RecursoNoEncontradoException("No existe la reseña con id " + id));
    }

    public ResenaDTO actualizar(int id, ResenaDTO dto) {
        obtener(id);                            // falla si no existe o está dada de baja
        repo.actualizar(aModelo(id, dto));      // solo se actualizan calificación y comentario
        return obtener(id);
    }

    public void eliminar(int id) {
        obtener(id);
        repo.eliminar(id);
    }

    // Regla que cruza dos campos: una reseña es de una atracción o de un local, no de ambos
    private void validarObjetivo(ResenaDTO d) {
        boolean ambos = d.idAtraccion() != null && d.idLocal() != null;
        boolean ninguno = d.idAtraccion() == null && d.idLocal() == null;
        if (ambos || ninguno) {
            throw new ValidacionException("La reseña debe ser de una atracción o de un local, pero no de ambos");
        }
    }

    private Resena aModelo(Integer id, ResenaDTO d) {
        return new Resena(id, d.idVisitante(), d.idAtraccion(), d.idLocal(),
                d.calificacion(), d.comentario(), null);
    }

    private ResenaDTO aDTO(Resena r) {
        return new ResenaDTO(r.idResena(), r.idVisitante(), r.idAtraccion(), r.idLocal(),
                r.calificacion(), r.comentario(), r.fecha());
    }
}