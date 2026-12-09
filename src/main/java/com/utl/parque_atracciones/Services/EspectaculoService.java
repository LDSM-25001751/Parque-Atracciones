package com.utl.parque_atracciones.Services;

import com.utl.parque_atracciones.Models.Espectaculo;
import com.utl.parque_atracciones.Exceptions.RecursoNoEncontradoException;
import com.utl.parque_atracciones.Exceptions.ValidacionException;
import com.utl.parque_atracciones.Repositories.EspectaculoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EspectaculoService {

    private final EspectaculoRepository repo;

    public EspectaculoService(EspectaculoRepository repo) {
        this.repo = repo;
    }

    public int crear(Espectaculo e) {
        Espectaculo limpio = normalizar(e);
        validar(limpio);
        return repo.crear(limpio);
    }

    public List<Espectaculo> listar() {
        return repo.listar();
    }

    public Espectaculo obtener(int id) {
        return repo.buscarPorId(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el espectaculo con id " + id));
    }

    public void actualizar(Espectaculo e) {
        if (e.idEspectaculo() == null) {
            throw new ValidacionException("El id del espectaculo es obligatorio");
        }
        obtener(e.idEspectaculo());
        Espectaculo limpio = normalizar(e);
        validar(limpio);
        repo.actualizar(limpio);
    }

    public void eliminar(int id) {
        obtener(id);
        repo.eliminar(id);
    }

    public void reactivar(int id) {
        repo.reactivar(id);
    }

    private Espectaculo normalizar(Espectaculo e) {
        if (e == null) {
            throw new ValidacionException("Los datos del espectaculo son obligatorios");
        }
        return new Espectaculo(
                e.idEspectaculo(),
                e.idCategoriaEspectaculo(),
                limpiar(e.nombre()),
                limpiar(e.descripcion()),
                e.duracionMin(),
                limpiar(e.zona()),
                e.horaInicio(),
                e.activo()
        );
    }

    private String limpiar(String s) {
        if (s == null) return null;
        String t = s.trim();
        return t.isEmpty() ? null : t;
    }

    private void validar(Espectaculo e) {
        if (e.idCategoriaEspectaculo() == null || e.idCategoriaEspectaculo() <= 0) {
            throw new ValidacionException("La categoria del espectaculo es obligatoria");
        }
        if (e.nombre() == null) {
            throw new ValidacionException("El nombre del espectaculo es obligatorio");
        }
        if (e.nombre().length() > 80) {
            throw new ValidacionException("El nombre del espectaculo no puede pasar de 80 caracteres");
        }
        if (e.descripcion() != null && e.descripcion().length() > 250) {
            throw new ValidacionException("La descripcion no puede pasar de 250 caracteres");
        }
        if (e.duracionMin() != null && (e.duracionMin() <= 0 || e.duracionMin() > 32767)) {
            throw new ValidacionException("La duracion en minutos no es valida");
        }
        if (e.zona() != null && e.zona().length() > 60) {
            throw new ValidacionException("La zona no puede pasar de 60 caracteres");
        }
    }
}