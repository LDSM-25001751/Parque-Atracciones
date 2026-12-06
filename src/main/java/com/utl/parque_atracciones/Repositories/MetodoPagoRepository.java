package com.utl.parque_atracciones.Repositories;

import com.utl.parque_atracciones.Exceptions.ValidacionException;
import com.utl.parque_atracciones.Models.MetodoPago;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public class MetodoPagoRepository {

    private final JdbcTemplate jdbc;

    public MetodoPagoRepository(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    private final RowMapper<MetodoPago> mapper = (rs, i) -> new MetodoPago(
            rs.getInt("id_metodo_pago"),
            rs.getString("nombre"));

    public int crear(MetodoPago m) {
        try {
            return jdbc.queryForObject("CALL sp_metodo_pago_crear(?)", Integer.class, m.nombre());
        } catch (DataAccessException e) { throw traducir(e); }
    }

    public List<MetodoPago> listar() {
        return jdbc.query("CALL sp_metodo_pago_listar()", mapper);
    }

    public Optional<MetodoPago> buscarPorId(int id) {
        return jdbc.query("CALL sp_metodo_pago_obtener(?)", mapper, id).stream().findFirst();
    }

    public void actualizar(MetodoPago m) {
        try {
            jdbc.update("CALL sp_metodo_pago_actualizar(?,?)", m.idMetodoPago(), m.nombre());
        } catch (DataAccessException e) { throw traducir(e); }
    }

    public void eliminar(int id) {          // baja lógica
        try {
            jdbc.update("CALL sp_metodo_pago_eliminar(?)", id);
        } catch (DataAccessException e) { throw traducir(e); }
    }

    public void reactivar(int id) {
        try {
            jdbc.update("CALL sp_metodo_pago_reactivar(?)", id);
        } catch (DataAccessException e) { throw traducir(e); }
    }

    // Convierte los SIGNAL 45000 de MySQL en ValidacionException
    private RuntimeException traducir(DataAccessException e) {
        if (e instanceof DuplicateKeyException) {
            return new ValidacionException("Ya existe un método de pago con ese nombre");
        }
        Throwable causa = e.getMostSpecificCause();
        if (causa instanceof SQLException s && "45000".equals(s.getSQLState())) {
            return new ValidacionException(s.getMessage());
        }
        return e;
    }
}