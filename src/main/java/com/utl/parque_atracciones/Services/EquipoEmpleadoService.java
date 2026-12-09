package com.utl.parque_atracciones.Services;

import com.utl.parque_atracciones.DTOs.EquipoEmpleadoRequestDTO;
import com.utl.parque_atracciones.Exceptions.RecursoNoEncontradoException;
import com.utl.parque_atracciones.Models.EquipoEmpleado;
import com.utl.parque_atracciones.Repositories.EquipoEmpleadoRepository;

import org.springframework.stereotype.Service;

import java.util.List;

// El servicio construye el modelo a partir del DTO y conmprueba que la asignación exista
// antes de de actualizarla o eliminarla
@Service
public class EquipoEmpleadoService {

    private final EquipoEmpleadoRepository repository;

    public EquipoEmpleadoService(EquipoEmpleadoRepository repository) {
        this.repository = repository;
    }

    // CONVERTIR DTO A MODELO
    private EquipoEmpleado convertirModelo(
            Integer idEquipo,
            EquipoEmpleadoRequestDTO dto) {

        return new EquipoEmpleado(
                idEquipo,
                dto.idEmpleado(),
                dto.fechaAsignacion(),
                true
        );
    }

    // CREATE
    public EquipoEmpleado create(
            Integer idEquipo,
            EquipoEmpleadoRequestDTO dto) {

        EquipoEmpleado asignacion = convertirModelo(idEquipo, dto);

        return repository.create(asignacion);
    }

    // GET ALL
    public List<EquipoEmpleado> findAll() {
        return repository.findAll();
    }

    // GET BY ID COMPUESTO
    public EquipoEmpleado findById(
            Integer idEquipo,
            Integer idEmpleado) {

        return repository.findById(idEquipo, idEmpleado)
                .orElseThrow(() -> new RecursoNoEncontradoException("No se encontró la asignación del equipo " + idEquipo + " con el empleado " + idEmpleado)
                );
    }

    // UPDATE
    public void update(Integer idEquipo, Integer idEmpleado, EquipoEmpleadoRequestDTO dto) {
        findById(idEquipo, idEmpleado);
        EquipoEmpleado asignacion = convertirModelo(idEquipo, dto);

        if (!idEmpleado.equals(dto.idEmpleado())) {
            throw new IllegalArgumentException("No se puede modificar el empleado de una asignación");
        }
// Proteccion adicional: la URL identifica la asignación y no se permite cambiar uno de los componentes de su clave primaria

        repository.update(idEquipo, idEmpleado, asignacion);
    }

    // DELETE LOGICO
    public void delete(Integer idEquipo, Integer idEmpleado) {

        findById(idEquipo, idEmpleado);

        repository.delete(idEquipo, idEmpleado);
    }

    // REACTIVAR
    public void reactivar(Integer idEquipo, Integer idEmpleado) {

        repository.reactivar(idEquipo, idEmpleado);
    }
}
