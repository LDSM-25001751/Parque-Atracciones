package com.utl.parque_atracciones.Services;

import com.utl.parque_atracciones.DTOs.PersonaDTO;
import com.utl.parque_atracciones.Exceptions.RecursoNoEncontradoException;
import com.utl.parque_atracciones.Models.Persona;
import com.utl.parque_atracciones.Repositories.PersonaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonaService {

    private final PersonaRepository repo;

    public PersonaService(PersonaRepository repo) { this.repo = repo; }

    public PersonaDTO crear(PersonaDTO dto) {
        int id = repo.crear(aModelo(null, dto));
        return obtener(id);
    }

    public List<PersonaDTO> listar() {
        return repo.listar().stream().map(this::aDTO).toList();
    }

    public PersonaDTO obtener(int id) {
        return repo.buscarPorId(id).map(this::aDTO).orElseThrow(() ->
                new RecursoNoEncontradoException("No existe la persona con id " + id));
    }

    public PersonaDTO actualizar(int id, PersonaDTO dto) {
        obtener(id);                       // falla si no existe o está dada de baja
        repo.actualizar(aModelo(id, dto));
        return obtener(id);
    }

    public void eliminar(int id) {
        obtener(id);
        repo.eliminar(id);                 // el SP valida que no tenga visitante/empleado activo
    }

    public PersonaDTO reactivar(int id) {
        repo.reactivar(id);
        return obtener(id);
    }

    private Persona aModelo(Integer id, PersonaDTO d) {
        return new Persona(id, d.nombre(), d.apellido1(), d.apellido2(),
                d.fechaNacimiento(), d.genero(), d.telefono(), d.correo());
    }

    private PersonaDTO aDTO(Persona p) {
        return new PersonaDTO(p.idPersona(), p.nombre(), p.apellido1(), p.apellido2(),
                p.fechaNacimiento(), p.genero(), p.telefono(), p.correo());
    }
}
