package com.utl.parque_atracciones.Services;

import com.utl.parque_atracciones.DTOs.EquipoEspectaculoEmpleadoDTO;
import com.utl.parque_atracciones.Exceptions.RecursoNoEncontradoException;
import com.utl.parque_atracciones.Models.EquipoEspectaculoEmpleado;
import com.utl.parque_atracciones.Repositories.EquipoEspectaculoEmpleadoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipoEspectaculoEmpleadoService {

    private final EquipoEspectaculoEmpleadoRepository repo;

    public EquipoEspectaculoEmpleadoService(EquipoEspectaculoEmpleadoRepository repo) {
        this.repo = repo;
    }

    public EquipoEspectaculoEmpleadoDTO crear(EquipoEspectaculoEmpleadoDTO dto) {
        // el SP valida que el equipo y el empleado existan y esten activos, y que no haya duplicados
        repo.crear(aModelo(dto.idEquipoEspectaculo(), dto.idEmpleado(), dto));
        return obtener(dto.idEquipoEspectaculo(), dto.idEmpleado());
    }

    public List<EquipoEspectaculoEmpleadoDTO> listar() {
        return repo.listar().stream().map(this::aDTO).toList();
    }

    public EquipoEspectaculoEmpleadoDTO obtener(int idEquipoEspectaculo, int idEmpleado) {
        return repo.buscarPorId(idEquipoEspectaculo, idEmpleado).map(this::aDTO).orElseThrow(() ->
                new RecursoNoEncontradoException(
                        "No existe la asignacion del empleado " + idEmpleado + " en el equipo " + idEquipoEspectaculo
                ));
    }

    public EquipoEspectaculoEmpleadoDTO actualizar(int idEquipoEspectaculo, int idEmpleado, EquipoEspectaculoEmpleadoDTO dto) {
        obtener(idEquipoEspectaculo, idEmpleado);                          // falla si no existe o esta dado de baja
        repo.actualizar(aModelo(idEquipoEspectaculo, idEmpleado, dto));    // se actualiza el rol
        return obtener(idEquipoEspectaculo, idEmpleado);
    }

    public void eliminar(int idEquipoEspectaculo, int idEmpleado) {
        obtener(idEquipoEspectaculo, idEmpleado);
        repo.eliminar(idEquipoEspectaculo, idEmpleado);                    // baja logica en BD
    }

    public EquipoEspectaculoEmpleadoDTO reactivar(int idEquipoEspectaculo, int idEmpleado) {
        repo.reactivar(idEquipoEspectaculo, idEmpleado);                   // el SP valida que la asignacion exista y este inactiva
        return obtener(idEquipoEspectaculo, idEmpleado);
    }

    private EquipoEspectaculoEmpleado aModelo(int idEquipoEspectaculo, int idEmpleado, EquipoEspectaculoEmpleadoDTO d) {
        return new EquipoEspectaculoEmpleado(
                idEquipoEspectaculo,
                idEmpleado,
                d.rol(),
                d.activo()
        );
    }

    private EquipoEspectaculoEmpleadoDTO aDTO(EquipoEspectaculoEmpleado e) {
        return new EquipoEspectaculoEmpleadoDTO(
                e.idEquipoEspectaculo(),
                e.idEmpleado(),
                e.rol(),
                e.activo()
        );
    }
}