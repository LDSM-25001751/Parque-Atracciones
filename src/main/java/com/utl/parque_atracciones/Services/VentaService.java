package com.utl.parque_atracciones.Services;

import com.utl.parque_atracciones.DTOs.VentaDTO;
import com.utl.parque_atracciones.Exceptions.RecursoNoEncontradoException;
import com.utl.parque_atracciones.Models.Venta;
import com.utl.parque_atracciones.Repositories.VentaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Capa intermedia entre el Controller y el Repository para las ventas del parque.
// Convierte entre DTO y Model, comprueba que el producto exista antes de actualizar o
// eliminar y, después de cada cambio, vuelve a consultar el registro para devolver el dato ya actualizado.

@Service
public class VentaService {

    private final VentaRepository repo;

    public VentaService(VentaRepository repo) { this.repo = repo; }

    public VentaDTO crear(VentaDTO dto) {
        // el SP valida local, empleado (activo y del mismo local) y método de pago; el total empieza en 0
        int id = repo.crear(aModelo(null, dto));
        return obtener(id);
    }

    public List<VentaDTO> listar() {
        return repo.listar().stream().map(this::aDTO).toList();
    }

    public VentaDTO obtener(int id) {
        return repo.buscarPorId(id).map(this::aDTO).orElseThrow(() ->
                new RecursoNoEncontradoException("No existe la venta con id " + id));
    }

    public VentaDTO actualizar(int id, VentaDTO dto) {
        obtener(id);                        // falla si no existe o está cancelada
        repo.actualizar(aModelo(id, dto));  // solo cambian empleado y método de pago
        return obtener(id);
    }

    public void eliminar(int id) {
        obtener(id);
        repo.eliminar(id);                  // cancela la venta y regresa el stock de sus detalles
    }

    public VentaDTO reactivar(int id) {
        repo.reactivar(id);                 // vuelve a descontar el stock (si alcanza)
        return obtener(id);
    }

    private Venta aModelo(Integer id, VentaDTO d) {
        return new Venta(id, d.idLocal(), null, d.idEmpleado(), d.idMetodoPago(), null, null, null);
    }

    private VentaDTO aDTO(Venta v) {
        return new VentaDTO(v.idVenta(), v.idLocal(), v.local(), v.idEmpleado(),
                v.idMetodoPago(), v.metodoPago(), v.fechaHora(), v.total());
    }
}