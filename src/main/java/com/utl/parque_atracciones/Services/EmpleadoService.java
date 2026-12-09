package com.utl.parque_atracciones.Services;

import com.utl.parque_atracciones.DTOs.EmpleadoDTO;
import com.utl.parque_atracciones.Exceptions.RecursoNoEncontradoException;
import com.utl.parque_atracciones.Models.Empleado;
import com.utl.parque_atracciones.Repositories.EmpleadoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpleadoService {

    private final EmpleadoRepository repo;

    public EmpleadoService(EmpleadoRepository repo) { this.repo = repo; }

    public EmpleadoDTO crear(EmpleadoDTO dto) {
        // el SP valida que la persona y el cargo existan, que la persona no sea ya empleado y el local
        int id = repo.crear(aModelo(null, dto));
        return obtener(id);
    }

    public List<EmpleadoDTO> listar() {
        return repo.listar().stream().map(this::aDTO).toList();
    }

    public EmpleadoDTO obtener(int id) {
        return repo.buscarPorId(id).map(this::aDTO).orElseThrow(() ->
                new RecursoNoEncontradoException("No existe el empleado con id " + id));
    }

    public EmpleadoDTO actualizar(int id, EmpleadoDTO dto) {
        obtener(id);                            // falla si no existe o está dado de baja
        repo.actualizar(aModelo(id, dto));      // se actualizan cargo, local, fecha y salario
        return obtener(id);
    }

    public void eliminar(int id) {
        obtener(id);
        repo.eliminar(id);                      // el SP valida que no tenga reportes sin cerrar
    }

    public EmpleadoDTO reactivar(int id) {
        repo.reactivar(id);                     // el SP valida que persona y cargo estén activos
        return obtener(id);
    }

    private Empleado aModelo(Integer id, EmpleadoDTO d) {
        return new Empleado(id, d.idPersona(), null, null, null, null, null,
                d.idCargo(), null, d.idLocal(), d.fechaContratacion(), d.salario());
    }

    private EmpleadoDTO aDTO(Empleado e) {
        return new EmpleadoDTO(e.idEmpleado(), e.idPersona(), e.nombre(), e.apellido1(), e.apellido2(),
                e.telefono(), e.correo(), e.idCargo(), e.cargo(), e.idLocal(),
                e.fechaContratacion(), e.salario());
    }
}