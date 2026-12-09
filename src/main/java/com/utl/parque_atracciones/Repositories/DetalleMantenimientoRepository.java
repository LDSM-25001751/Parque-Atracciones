package com.utl.parque_atracciones.Repositories;

import com.utl.parque_atracciones.Exceptions.ValidacionException;
import com.utl.parque_atracciones.Models.DetalleMantenimiento;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

// El repositorio ejecutará los procedimientos almacenados y convertirá los resultados en objetos DetalleMantenimiento

@Repository
public class DetalleMantenimientoRepository {

    private final JdbcTemplate jdbc;

    public DetalleMantenimientoRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private final RowMapper<DetalleMantenimiento> mapper = (rs, rowNum) ->
            new DetalleMantenimiento(
                    rs.getObject("id_detalle_mantenimiento", Integer.class),
                    rs.getObject("id_mantenimiento", Integer.class),
                    rs.getObject("id_atraccion", Integer.class),
                    rs.getString("descripcion_trabajo"),
                    rs.getBigDecimal("costo"),
                    rs.getBoolean("activo")
            );

    // CREATE
    public Integer create(DetalleMantenimiento detalle) {
        try {
            return jdbc.queryForObject(
                    "CALL sp_detalle_mantenimiento_create(?, ?, ?, ?)",
                    Integer.class,
                    detalle.idMantenimiento(),
                    detalle.idAtraccion(),
                    detalle.descripcionTrabajo(),
                    detalle.costo()
            );
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    // GET ALL
    public List<DetalleMantenimiento> findAll() {
        try {
            return jdbc.query(
                    "CALL sp_detalle_mantenimiento_get_all()",
                    mapper
            );
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    // GET BY ID
    public Optional<DetalleMantenimiento> findById(Integer id) {
        try {
            return jdbc.query(
                    "CALL sp_detalle_mantenimiento_get_by_id(?)",
                    mapper,
                    id
            ).stream().findFirst();
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    // UPDATE
    public void update(Integer id, DetalleMantenimiento detalle) {
        try {
            jdbc.update(
                    "CALL sp_detalle_mantenimiento_update(?, ?, ?, ?, ?)",
                    id,
                    detalle.idMantenimiento(),
                    detalle.idAtraccion(),
                    detalle.descripcionTrabajo(),
                    detalle.costo()
            );
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    // DELETE LOGICO
    public void delete(Integer id) {
        try {
            jdbc.update(
                    "CALL sp_detalle_mantenimiento_delete(?)",
                    id
            );
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    // REACTIVAR
    public void reactivar(Integer id) {
        try {
            jdbc.update(
                    "CALL sp_detalle_mantenimiento_reactivar(?)",
                    id
            );
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    // TRADUCIR ERRORES DE MYSQL
    private RuntimeException traducir(DataAccessException e) {

        Throwable causa = e.getMostSpecificCause();

        if (causa instanceof SQLException sql
                && "45000".equals(sql.getSQLState())) {

            return new ValidacionException(sql.getMessage());
        }

        return e;
    }
}
