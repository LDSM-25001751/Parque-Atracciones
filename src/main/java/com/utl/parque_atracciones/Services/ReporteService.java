package com.utl.parque_atracciones.Services;

import com.utl.parque_atracciones.DTOs.ReporteDTO;
import com.utl.parque_atracciones.DTOs.ReporteMantenimientoResponseDTO;
import com.utl.parque_atracciones.DTOs.ReporteResumenDTO;
import com.utl.parque_atracciones.Exceptions.RecursoNoEncontradoException;
import com.utl.parque_atracciones.Models.Reporte;
import com.utl.parque_atracciones.Repositories.ReporteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReporteService {

    private final ReporteRepository repo;

    public ReporteService(ReporteRepository repo) { this.repo = repo; }

    public ReporteDTO crear(ReporteDTO dto) {
        // el SP valida que el tipo, el empleado y la atracción existan
        int id = repo.crear(aModelo(null, dto));
        return obtener(id);
    }

    public List<ReporteDTO> listar() {
        return repo.listar().stream().map(this::aDTO).toList();
    }

    public ReporteDTO obtener(int id) {
        return repo.buscarPorId(id).map(this::aDTO).orElseThrow(() ->
                new RecursoNoEncontradoException("No existe el reporte con id " + id));
    }

    public ReporteDTO actualizar(int id, ReporteDTO dto) {
        obtener(id);                            // falla si no existe o está dado de baja
        repo.actualizar(aModelo(id, dto));      // se actualizan tipo, descripción y estado
        return obtener(id);
    }

    public void eliminar(int id) {
        obtener(id);
        repo.eliminar(id);
    }

    private Reporte aModelo(Integer id, ReporteDTO d) {
        return new Reporte(id, d.idTipoReporte(), null, d.idEmpleado(), d.idAtraccion(),
                d.descripcion(), null, d.estado());
    }

    private ReporteDTO aDTO(Reporte r) {
        return new ReporteDTO(r.idReporte(), r.idTipoReporte(), r.tipoReporte(), r.idEmpleado(),
                r.idAtraccion(), r.descripcion(), r.fechaHora(), r.estado());
    }


    public List<ReporteMantenimientoResponseDTO> getMantenimientos(
            Integer idReporte) {

        obtener(idReporte);

        return repo.getMantenimientos(idReporte);
    }

    public List<ReporteResumenDTO> getAllConMantenimientos() {

        return repo.getAllConMantenimientos();
    }
}