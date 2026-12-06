package com.utl.parque_atracciones.Services;

import com.utl.parque_atracciones.DTOs.Persona;
import com.utl.parque_atracciones.Exceptions.RecursoNoEncontradoException;
import com.utl.parque_atracciones.Exceptions.ValidacionException;
import com.utl.parque_atracciones.Repositories.PersonaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Service
public class PersonaService {

    private static final Set<String> GENEROS =Set.of("M","F","OTRO");
    private static final String REGEX_CORREO = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

    private final PersonaRepository  repo;

    public PersonaService(PersonaRepository  repo) {
        this.repo = repo;
    }

    public int crear(Persona p){
        Persona limpia = normalizar(p);
        validar(limpia);
        return repo.crear(limpia);
    }

    public List<Persona> listar(){
        return repo.listar();
    }
    public Persona obtener(int id){
        return repo.buscarPorId(id).orElseThrow(() ->
                new RecursoNoEncontradoException("No existe la persona con id " +id));
    }

    public void actualizar(Persona p){
        obtener(p.idPersona());
        Persona limpia = normalizar(p);
        validar(limpia);
        repo.actualizar(limpia);
    }

    public void eliminar(int id){
        obtener(id);
        repo.eliminar(id);
    }

    public void reactivar(int id){
        repo.reactivar(id);
    }
    // Quita espacios y convierte textos vacíos en null

    private Persona normalizar(Persona p) {
        return new Persona(p.idPersona(),
                limpiar(p.nombre()), limpiar(p.apellido1()), limpiar(p.apellido2()),
                p.fechaNacimiento(), limpiar(p.genero()), limpiar(p.telefono()), limpiar(p.correo()));
    }

    private String limpiar(String s) {
        if (s == null) return null;
        String t = s.trim();
        return t.isEmpty() ? null : t;
    }

    private void validar(Persona p) {
        if (p.nombre() == null)
            throw new ValidacionException("El nombre es obligatorio");
        if (p.nombre().length() > 60)
            throw new ValidacionException("El nombre no puede pasar de 60 caracteres");

        if (p.apellido1() == null)
            throw new ValidacionException("El primer apellido es obligatorio");
        if (p.apellido1().length() > 60)
            throw new ValidacionException("El primer apellido no puede pasar de 60 caracteres");

        if (p.apellido2() != null && p.apellido2().length() > 60)
            throw new ValidacionException("El segundo apellido no puede pasar de 60 caracteres");

        if (p.fechaNacimiento() != null && p.fechaNacimiento().isAfter(LocalDate.now()))
            throw new ValidacionException("La fecha de nacimiento no puede ser futura");

        if (p.genero() != null && !GENEROS.contains(p.genero()))
            throw new ValidacionException("El género debe ser M, F u OTRO");

        if (p.telefono() == null)
            throw new ValidacionException("El teléfono es obligatorio");
        if (!p.telefono().matches("\\d{10}"))
            throw new ValidacionException("El teléfono debe tener exactamente 10 dígitos numéricos");

        if (p.correo() != null) {
            if (p.correo().length() > 100)
                throw new ValidacionException("El correo no puede pasar de 100 caracteres");
            if (!p.correo().matches(REGEX_CORREO))
                throw new ValidacionException("El correo no tiene un formato válido");
        }
    }
}
