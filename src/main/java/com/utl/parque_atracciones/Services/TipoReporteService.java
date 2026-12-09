package com.utl.parque_atracciones.Services;

import com.utl.parque_atracciones.DTOs.TipoReporteDTO;
import com.utl.parque_atracciones.Exceptions.RecursoNoEncontradoException;
import com.utl.parque_atracciones.Models.TipoReporte;
import com.utl.parque_atracciones.Repositories.TipoReporteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TipoReporteService {

    private final TipoReporteRepository repo;

    public TipoReporteService(TipoReporteRepository repo) { this.repo = repo; }

    public TipoReporteDTO crear(TipoReporteDTO dto) {
        int id = repo.crear(aModelo(null, dto));
        return obtener(id);
    }

    public List<TipoReporteDTO> listar() {
        return repo.listar().stream().map(this::aDTO).toList();
    }

    public TipoReporteDTO obtener(int id) {
        return repo.buscarPorId(id).map(this::aDTO).orElseThrow(() ->
                new RecursoNoEncontradoException("No existe el tipo de reporte con id " + id));
    }

    public TipoReporteDTO actualizar(int id, TipoReporteDTO dto) {
        obtener(id);                    // falla si no existe o está dado de baja
        repo.actualizar(aModelo(id, dto));
        return obtener(id);
    }

    public void eliminar(int id) {
        obtener(id);
        repo.eliminar(id);              // el SP valida que no haya reportes activos de este tipo
    }

    public TipoReporteDTO reactivar(int id) {
        repo.reactivar(id);
        return obtener(id);
    }

    private TipoReporte aModelo(Integer id, TipoReporteDTO d) {
        return new TipoReporte(id, d.nombre(), d.descripcion());
    }

    private TipoReporteDTO aDTO(TipoReporte t) {
        return new TipoReporteDTO(t.idTipoReporte(), t.nombre(), t.descripcion());
    }
}