package com.utl.parque_atracciones.Services;

import com.utl.parque_atracciones.DTOs.MetodoPagoDTO;
import com.utl.parque_atracciones.Exceptions.RecursoNoEncontradoException;
import com.utl.parque_atracciones.Models.MetodoPago;
import com.utl.parque_atracciones.Repositories.MetodoPagoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
// Capa intermedia entre el Controller y el Repository para la forma en que se paga una venta (efectivo, tarjeta,
// transferencia, etc.). Convierte entre DTO y Model, comprueba que el método de pago exista antes de actualizar
//  o eliminar.

@Service
public class MetodoPagoService {

    private final MetodoPagoRepository repo;

    public MetodoPagoService(MetodoPagoRepository repo) { this.repo = repo; }

    public MetodoPagoDTO crear(MetodoPagoDTO dto) {
        int id = repo.crear(aModelo(null, dto));
        return obtener(id);
    }

    public List<MetodoPagoDTO> listar() {
        return repo.listar().stream().map(this::aDTO).toList();
    }

    public MetodoPagoDTO obtener(int id) {
        return repo.buscarPorId(id).map(this::aDTO).orElseThrow(() ->
                new RecursoNoEncontradoException("No existe el método de pago con id " + id));
    }

    public MetodoPagoDTO actualizar(int id, MetodoPagoDTO dto) {
        obtener(id);                        // No permite continuar si no existe o está dado de baja
        repo.actualizar(aModelo(id, dto));
        return obtener(id);
    }

    public void eliminar(int id) {
        obtener(id);
        repo.eliminar(id);                  // las ventas anteriores conservan su método de pago
    }

    public MetodoPagoDTO reactivar(int id) {
        repo.reactivar(id);
        return obtener(id);
    }

    private MetodoPago aModelo(Integer id, MetodoPagoDTO d) {
        return new MetodoPago(id, d.nombre());
    }

    private MetodoPagoDTO aDTO(MetodoPago m) {
        return new MetodoPagoDTO(m.idMetodoPago(), m.nombre());
    }
}