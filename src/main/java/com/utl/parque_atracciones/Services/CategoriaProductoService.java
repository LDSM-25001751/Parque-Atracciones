package com.utl.parque_atracciones.Services;

import com.utl.parque_atracciones.DTOs.CategoriaProductoDTO;
import com.utl.parque_atracciones.Exceptions.RecursoNoEncontradoException;
import com.utl.parque_atracciones.Models.CategoriaProducto;
import com.utl.parque_atracciones.Repositories.CategoriaProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Capa intermedia entre Controller y Repository. Convierte entre DTO y model,
// comprueba que la categoría exista antes de actualizar o eliminar.

@Service
public class CategoriaProductoService {

    private final CategoriaProductoRepository repo;

    public CategoriaProductoService(CategoriaProductoRepository repo) {
        this.repo = repo;
    }

    public CategoriaProductoDTO crear(CategoriaProductoDTO dto) {
        int id = repo.crear(aModelo(null,dto));
        return obtener(id);
    }

    public List<CategoriaProductoDTO> listar() {
        return repo.listar().stream().map(this::aDTO).toList();
    }

    public CategoriaProductoDTO obtener(int id) {
        return repo.buscarPorId(id).map(this::aDTO).orElseThrow(() ->
                new RecursoNoEncontradoException("No existe la categoría con el id " + id));
    }

    public CategoriaProductoDTO actualizar(int id, CategoriaProductoDTO dto) {
        obtener(id);
        repo.actualizar(aModelo(id, dto));
        return obtener(id);
    }

    public void eliminar(int id) {
        obtener(id);
        repo.eliminar(id);                // el SP valida que no tenga productos activos
    }

    public CategoriaProductoDTO reactivar(int id) {
        repo.reactivar(id);
        return obtener(id);
    }

    private CategoriaProducto aModelo(Integer id, CategoriaProductoDTO d) {
        return new CategoriaProducto(id,d.nombre(), d.descripcion());
    }
    private CategoriaProducto aDTO(CategoriaProductoDTO c) {
        return new CategoriaProductoDTO(c.idCategoriaProducto(), c.nombre(), c.descripcion()
        );
    }
}
