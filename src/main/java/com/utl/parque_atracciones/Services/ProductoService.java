package com.utl.parque_atracciones.Services;

import com.utl.parque_atracciones.DTOs.ProductoDTO;
import com.utl.parque_atracciones.Exceptions.RecursoNoEncontradoException;
import com.utl.parque_atracciones.Models.Producto;
import com.utl.parque_atracciones.Repositories.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Capa intermedia entre el Controller y el Repository para un artículo del catálogo general del parque.
// Convierte entre DTO y Model, comprueba que el producto exista antes de actualizar o
// eliminar y, después de cada cambio, vuelve a consultar el registro para devolver el dato ya actualizado.

@Service
public class ProductoService {

    private final ProductoRepository repo;

    public ProductoService(ProductoRepository repo) { this.repo = repo; }

    public ProductoDTO crear(ProductoDTO dto) {
        // el SP valida que la categoría exista y que no haya otro producto igual en la categoría
        int id = repo.crear(aModelo(null, dto));
        return obtener(id);
    }

    public List<ProductoDTO> listar() {
        return repo.listar().stream().map(this::aDTO).toList();
    }

    public ProductoDTO obtener(int id) {
        return repo.buscarPorId(id).map(this::aDTO).orElseThrow(() ->
                new RecursoNoEncontradoException("No existe el producto con id " + id));
    }

    public ProductoDTO actualizar(int id, ProductoDTO dto) {
        obtener(id);
        repo.actualizar(aModelo(id, dto));
        return obtener(id);
    }

    public void eliminar(int id) {
        obtener(id);
        repo.eliminar(id);                  // el SP valida que no se venda en ningún local
    }

    public ProductoDTO reactivar(int id) {
        repo.reactivar(id);                 // el SP valida que su categoría esté activa
        return obtener(id);
    }

    private Producto aModelo(Integer id, ProductoDTO d) {
        return new Producto(id, d.idCategoriaProducto(), null, d.nombre(), d.descripcion(), d.precioBase());
    }

    private ProductoDTO aDTO(Producto p) {
        return new ProductoDTO(p.idProducto(), p.idCategoriaProducto(), p.categoria(),
                p.nombre(), p.descripcion(), p.precioBase());
    }
}

