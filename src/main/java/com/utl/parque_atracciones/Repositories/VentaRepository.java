package com.utl.parque_atracciones.Repositories;

import com.utl.parque_atracciones.Models.Venta;
import com.utl.parque_atracciones.Exceptions.ValidacionException;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

//

@Repository
public class VentaRepository {

    private final JdbcTemplate jdbc;

    public VentaRepository(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    private final RowMapper<Venta> mapper = (rs, i) -> new Venta(
            rs.getInt("id_venta"),
            rs.getInt("id_local"),
            rs.getString("local"),
            rs.getInt("id_empleado"),
            rs.getInt("id_metodo_pago"),
            rs.getString("metodo_pago"),
            rs.getTimestamp("fecha_hora").toLocalDateTime(),
            rs.getBigDecimal("total"));

    public int crear(Venta v) {
        try {
            return jdbc.queryForObject("CALL sp_venta_crear(?,?,?)", Integer.class,
                    v.idLocal(), v.idEmpleado(), v.idMetodoPago());
        } catch (DataAccessException e) { throw traducir(e); }
    }

    public List<Venta> listar() {
        return jdbc.query("CALL sp_venta_listar()", mapper);
    }

    public Optional<Venta> buscarPorId(int id) {
        return jdbc.query("CALL sp_venta_obtener(?)", mapper, id).stream().findFirst();
    }

    public void actualizar(Venta v) {
        try {
            jdbc.update("CALL sp_venta_actualizar(?,?,?)",
                    v.idVenta(), v.idEmpleado(), v.idMetodoPago());
        } catch (DataAccessException e) { throw traducir(e); }
    }

    public void eliminar(int id) {          // eliminación lógica = cancelar venta (regresa el stock)
        try {
            jdbc.update("CALL sp_venta_eliminar(?)", id);
        } catch (DataAccessException e) { throw traducir(e); }
    }

    public void reactivar(int id) {         // vuelve a descontar el stock
        try {
            jdbc.update("CALL sp_venta_reactivar(?)", id);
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