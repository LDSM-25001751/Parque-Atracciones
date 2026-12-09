package com.utl.parque_atracciones.Repositories;

import com.utl.parque_atracciones.Models.DetalleVenta;
import com.utl.parque_atracciones.Exceptions.ValidacionException;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

// Es el puente directo entre Java y el contenido de cada venta en MySQL, registrando sus datos (el subtotal, qué se
// vendió, etc.). Realiza lo siguiente: Ejecuta operaciones CRUD vía stored procedures, transforma filas en objetos
// y traduce errores de base de datos.

@Repository
public class DetalleVentaRepository {

    private final JdbcTemplate jdbc;

    public DetalleVentaRepository(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    private final RowMapper<DetalleVenta> mapper = (rs, i) -> new DetalleVenta(
            rs.getInt("id_detalle_venta"),
            rs.getInt("id_venta"),
            rs.getInt("id_producto"),
            rs.getString("producto"),
            rs.getInt("cantidad"),
            rs.getBigDecimal("precio_unitario"),
            rs.getBigDecimal("subtotal"));

    // Agrega el producto, descuenta el stock del local y recalcula el total de la venta
    public int agregar(int idVenta, Integer idProducto, int cantidad) {
        try {
            return jdbc.queryForObject("CALL sp_detalle_venta_agregar(?,?,?)", Integer.class,
                    idVenta, idProducto, cantidad);
        } catch (DataAccessException e) { throw traducir(e); }
    }

    public List<DetalleVenta> listarPorVenta(int idVenta) {
        return jdbc.query("CALL sp_detalle_venta_listar(?)", mapper, idVenta);
    }

    public Optional<DetalleVenta> buscarPorId(int idVenta, int idDetalle) {
        return jdbc.query("CALL sp_detalle_venta_obtener(?,?)", mapper, idVenta, idDetalle)
                .stream().findFirst();
    }

    public void actualizarCantidad(int idVenta, int idDetalle, int cantidad) {
        try {
            jdbc.update("CALL sp_detalle_venta_actualizar(?,?,?)", idVenta, idDetalle, cantidad);
        } catch (DataAccessException e) { throw traducir(e); }
    }

    public void eliminar(int idVenta, int idDetalle) {      // baja lógica: regresa el stock
        try {
            jdbc.update("CALL sp_detalle_venta_eliminar(?,?)", idVenta, idDetalle);
        } catch (DataAccessException e) { throw traducir(e); }
    }

    public void reactivar(int idVenta, int idDetalle) {
        try {
            jdbc.update("CALL sp_detalle_venta_reactivar(?,?)", idVenta, idDetalle);
        } catch (DataAccessException e) { throw traducir(e); }
    }

    private RuntimeException traducir(DataAccessException e) {
        Throwable causa = e.getMostSpecificCause();
        if (causa instanceof SQLException s && "45000".equals(s.getSQLState())) {
            return new ValidacionException(s.getMessage());
        }
        return e;
    }
}