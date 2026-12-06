package com.utl.parque_atracciones.Repositories;

import com.utl.parque_atracciones.Exceptions.ValidacionException;
import com.utl.parque_atracciones.Models.TipoReporte;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public class TipoReporteRepository {

    private final JdbcTemplate jdbc;

    public TipoReporteRepository(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    private final RowMapper<TipoReporte> mapper = (rs, i) -> new TipoReporte(
            rs.getInt("id_tipo_reporte"),
            rs.getString("nombre"),
            rs.getString("descripcion"));

    public int crear(TipoReporte t) {
        try {
            return jdbc.queryForObject("CALL sp_tipo_reporte_crear(?,?)", Integer.class,
                    t.nombre(), t.descripcion());
        } catch (DataAccessException e) { throw traducir(e); }
    }

    public List<TipoReporte> listar() {
        return jdbc.query("CALL sp_tipo_reporte_listar()", mapper);
    }

    public Optional<TipoReporte> buscarPorId(int id) {
        return jdbc.query("CALL sp_tipo_reporte_obtener(?)", mapper, id).stream().findFirst();
    }

    public void actualizar(TipoReporte t) {
        try {
            jdbc.update("CALL sp_tipo_reporte_actualizar(?,?,?)",
                    t.idTipoReporte(), t.nombre(), t.descripcion());
        } catch (DataAccessException e) { throw traducir(e); }
    }

    public void eliminar(int id) {          // baja lógica
        try {
            jdbc.update("CALL sp_tipo_reporte_eliminar(?)", id);
        } catch (DataAccessException e) { throw traducir(e); }
    }

    public void reactivar(int id) {
        try {
            jdbc.update("CALL sp_tipo_reporte_reactivar(?)", id);
        } catch (DataAccessException e) { throw traducir(e); }
    }

    // Convierte los SIGNAL 45000 de MySQL en ValidacionException
    private RuntimeException traducir(DataAccessException e) {
        if (e instanceof DuplicateKeyException) {
            return new ValidacionException("Ya existe un tipo de reporte con ese nombre");
        }
        Throwable causa = e.getMostSpecificCause();
        if (causa instanceof SQLException s && "45000".equals(s.getSQLState())) {
            return new ValidacionException(s.getMessage());
        }
        return e;
    }
}