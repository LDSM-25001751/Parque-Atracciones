package com.utl.parque_atracciones.Services;

import com.utl.parque_atracciones.DTOs.Equipo_Espectaculo_EmpleadoDTO;
import com.utl.parque_atracciones.Exceptions.RecursoNoEncontradoException;
import com.utl.parque_atracciones.Models.Equipo_Espectaculo_Empleado;
import com.utl.parque_atracciones.Repositories.EquipoEspectaculoEmpleadoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipoEspectaculoEmpleadoService {

    private final EquipoEspectaculoEmpleadoRepository repo;

    public EquipoEspectaculoEmpleadoService(EquipoEspectaculoEmpleadoRepository repo) {
        this.repo = repo;
    }

    public Equipo_Espectaculo_EmpleadoDTO crear(Equipo_Espectaculo_EmpleadoDTO dto) {
        // el SP valida que el equipo y el empleado existan y esten activos, y que no haya duplicados
        repo.crear(aModelo(dto.idEquipoEspectaculo(), dto.idEmpleado(), dto));
        return obtener(dto.idEquipoEspectaculo(), dto.idEmpleado());
    }

    public List<Equipo_Espectaculo_EmpleadoDTO> listar() {
        return repo.listar().stream().map(this::aDTO).toList();
    }

    public Equipo_Espectaculo_EmpleadoDTO obtener(int idEquipoEspectaculo, int idEmpleado) {
        return repo.buscarPorId(idEquipoEspectaculo, idEmpleado).map(this::aDTO).orElseThrow(() ->
                new RecursoNoEncontradoException(
                        "No existe la asignacion del empleado " + idEmpleado + " en el equipo " + idEquipoEspectaculo
                ));
    }

    public Equipo_Espectaculo_EmpleadoDTO actualizar(int idEquipoEspectaculo, int idEmpleado, Equipo_Espectaculo_EmpleadoDTO dto) {
        obtener(idEquipoEspectaculo, idEmpleado);                          // falla si no existe o esta dado de baja
        repo.actualizar(aModelo(idEquipoEspectaculo, idEmpleado, dto));    // se actualiza el rol
        return obtener(idEquipoEspectaculo, idEmpleado);
    }

    public void eliminar(int idEquipoEspectaculo, int idEmpleado) {
        obtener(idEquipoEspectaculo, idEmpleado);
        repo.eliminar(idEquipoEspectaculo, idEmpleado);                    // baja logica en BD
    }

    public Equipo_Espectaculo_EmpleadoDTO reactivar(int idEquipoEspectaculo, int idEmpleado) {
        repo.reactivar(idEquipoEspectaculo, idEmpleado);                   // el SP valida que la asignacion exista y este inactiva
        return obtener(idEquipoEspectaculo, idEmpleado);
    }

    private Equipo_Espectaculo_Empleado aModelo(int idEquipoEspectaculo, int idEmpleado, Equipo_Espectaculo_EmpleadoDTO d) {
        return new Equipo_Espectaculo_Empleado(
                idEquipoEspectaculo,
                idEmpleado,
                d.rol(),
                d.activo()
        );
    }

    private Equipo_Espectaculo_EmpleadoDTO aDTO(Equipo_Espectaculo_Empleado e) {
        return new Equipo_Espectaculo_EmpleadoDTO(
                e.idEquipoEspectaculo(),
                e.idEmpleado(),
                e.rol(),
                e.activo()
        );
    }
}