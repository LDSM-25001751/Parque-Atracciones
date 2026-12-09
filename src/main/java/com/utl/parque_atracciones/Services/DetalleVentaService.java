package com.utl.parque_atracciones.Services;

import com.utl.parque_atracciones.DTOs.DetalleVentaDTO;
import com.utl.parque_atracciones.Exceptions.RecursoNoEncontradoException;
import com.utl.parque_atracciones.Exceptions.ValidacionException;
import com.utl.parque_atracciones.Models.DetalleVenta;
import com.utl.parque_atracciones.Repositories.DetalleVentaRepository;
import com.utl.parque_atracciones.Repositories.VentaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Capa intermedia entre Controller y Repository. Convierte entre DTO y model,
// comprueba que los detalles existan antes de actualizar o eliminar.
@Service
public class DetalleVentaService {

    private final DetalleVentaRepository repo;
    private final VentaRepository ventaRepo;

    public DetalleVentaService(DetalleVentaRepository repo, VentaRepository ventaRepo) {
        this.repo = repo;
        this.ventaRepo = ventaRepo;
    }

    public DetalleVentaDTO crear(int idVenta, DetalleVentaDTO dto) {
        validarVenta(idVenta);
        if (dto.idProducto() == null) {
            throw new ValidacionException("El producto es obligatorio");
        }
        // el SP toma el precio del local, valida stock, lo descuenta y recalcula el total
        int id = repo.agregar(idVenta, dto.idProducto(), dto.cantidad());
        return obtener(idVenta, id);
    }

    public List<DetalleVentaDTO> listar(int idVenta) {
        validarVenta(idVenta);
        return repo.listarPorVenta(idVenta).stream().map(this::aDTO).toList();
    }

    public DetalleVentaDTO obtener(int idVenta, int idDetalle) {
        validarVenta(idVenta);
        return repo.buscarPorId(idVenta, idDetalle).map(this::aDTO).orElseThrow(() ->
                new RecursoNoEncontradoException(
                        "No existe el detalle " + idDetalle + " en la venta " + idVenta));
    }

    public DetalleVentaDTO actualizar(int idVenta, int idDetalle, DetalleVentaDTO dto) {
        obtener(idVenta, idDetalle);
        repo.actualizarCantidad(idVenta, idDetalle, dto.cantidad());   // ajusta stock y total
        return obtener(idVenta, idDetalle);
    }

    public void eliminar(int idVenta, int idDetalle) {
        obtener(idVenta, idDetalle);
        repo.eliminar(idVenta, idDetalle);                      // regresa stock y baja el total
    }

    public DetalleVentaDTO reactivar(int idVenta, int idDetalle) {
        validarVenta(idVenta);
        repo.reactivar(idVenta, idDetalle);
        return obtener(idVenta, idDetalle);
    }

    private void validarVenta(int idVenta) {
        ventaRepo.buscarPorId(idVenta).orElseThrow(() ->
                new RecursoNoEncontradoException("No existe la venta con id " + idVenta));
    }

    private DetalleVentaDTO aDTO(DetalleVenta d) {
        return new DetalleVentaDTO(d.idDetalleVenta(), d.idVenta(), d.idProducto(), d.producto(),
                d.cantidad(), d.precioUnitario(), d.subtotal());
    }
}

