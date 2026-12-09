package com.utl.parque_atracciones.Services;

import com.utl.parque_atracciones.Models.Categoria_Espectaculo;
import com.utl.parque_atracciones.Exceptions.RecursoNoEncontradoException;
import com.utl.parque_atracciones.Exceptions.ValidacionException;
import com.utl.parque_atracciones.Repositories.CategoriaEspectaculoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaEspectaculoService {

    private final CategoriaEspectaculoRepository repo;

    public CategoriaEspectaculoService(CategoriaEspectaculoRepository repo) {
        this.repo = repo;
    }

    public int crear(Categoria_Espectaculo c) {
        Categoria_Espectaculo limpio = normalizar(c);
        validar(limpio);
        return repo.crear(limpio);
    }

    public List<Categoria_Espectaculo> listar() {
        return repo.listar();
    }

    public Categoria_Espectaculo obtener(int id) {
        return repo.buscarPorId(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe la categoria de espectaculo con id " + id));
    }

    public void actualizar(Categoria_Espectaculo c) {
        if (c == null || c.idCategoriaEspectaculo() == null) {
            throw new ValidacionException("El id de la categoria es obligatorio");
        }
        obtener(c.idCategoriaEspectaculo());
        Categoria_Espectaculo limpio = normalizar(c);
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

    private Categoria_Espectaculo normalizar(Categoria_Espectaculo c) {
        if (c == null) {
            throw new ValidacionException("Los datos de la categoria son obligatorios");
        }
        return new Categoria_Espectaculo(
                c.idCategoriaEspectaculo(),
                limpiar(c.nombre()),
                limpiar(c.descripcion()),
                c.activo()
        );
    }

    private String limpiar(String s) {
        if (s == null) return null;
        String t = s.trim();
        return t.isEmpty() ? null : t;
    }

    private void validar(Categoria_Espectaculo c) {
        if (c.nombre() == null) {
            throw new ValidacionException("El nombre de la categoria es obligatorio");
        }
        if (c.nombre().length() > 60) {
            throw new ValidacionException("El nombre de la categoria no puede pasar de 60 caracteres");
        }
        if (c.descripcion() != null && c.descripcion().length() > 200) {
            throw new ValidacionException("La descripcion no puede pasar de 200 caracteres");
        }
    }
}