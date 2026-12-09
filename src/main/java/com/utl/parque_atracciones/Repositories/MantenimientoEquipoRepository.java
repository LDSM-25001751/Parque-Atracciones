package com.utl.parque_atracciones.Repositories;

import com.utl.parque_atracciones.Exceptions.ValidacionException;
import com.utl.parque_atracciones.Models.MantenimientoEquipo;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MantenimientoEquipoRepository {

    private final JdbcTemplate jdbcTemplate;

    public MantenimientoEquipoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<MantenimientoEquipo> rowMapper = (rs, rowNum) ->
            new MantenimientoEquipo(
                    rs.getInt("id_mantenimiento"),
                    rs.getInt("id_equipo"),
                    rs.getString("nombre_equipo"),
                    rs.getString("nombre_atraccion"),
                    rs.getTimestamp("fecha_asignacion").toLocalDateTime(),
                    rs.getString("observaciones"),
                    rs.getBoolean("activo")
            );

    public void create(MantenimientoEquipo asignacion) {
        try {
            jdbcTemplate.update(
                    "CALL sp_mantenimiento_equipo_create(?, ?, ?, ?)",
                    asignacion.idMantenimiento(),
                    asignacion.idEquipo(),
                    asignacion.fechaAsignacion(),
                    asignacion.observaciones()
            );
        } catch (DataAccessException e) {
            throw traducirError(e);
        }
    }

    public void update(
            Integer idMantenimiento,
            MantenimientoEquipo asignacion) {

        try {
            jdbcTemplate.update(
                    "CALL sp_mantenimiento_equipo_update(?, ?, ?, ?)",
                    idMantenimiento,
                    asignacion.idEquipo(),
                    asignacion.fechaAsignacion(),
                    asignacion.observaciones()
            );
        } catch (DataAccessException e) {
            throw traducirError(e);
        }
    }

    public List<MantenimientoEquipo> getAll() {
        try {
            return jdbcTemplate.query(
                    "CALL sp_mantenimiento_equipo_get_all()",
                    rowMapper
            );
        } catch (DataAccessException e) {
            throw traducirError(e);
        }
    }

    public MantenimientoEquipo getById(
            Integer idMantenimiento,
            Integer idEquipo) {

        try {
            List<MantenimientoEquipo> resultados = jdbcTemplate.query(
                    "CALL sp_mantenimiento_equipo_get_by_id(?, ?)",
                    rowMapper,
                    idMantenimiento,
                    idEquipo
            );

            return resultados.isEmpty() ? null : resultados.get(0);

        } catch (DataAccessException e) {
            throw traducirError(e);
        }
    }

    public void delete(Integer idMantenimiento, Integer idEquipo) {
        try {
            jdbcTemplate.update(
                    "CALL sp_mantenimiento_equipo_delete(?, ?)",
                    idMantenimiento,
                    idEquipo
            );
        } catch (DataAccessException e) {
            throw traducirError(e);
        }
    }

    public void reactivar(Integer idMantenimiento, Integer idEquipo) {
        try {
            jdbcTemplate.update(
                    "CALL sp_mantenimiento_equipo_reactivar(?, ?)",
                    idMantenimiento,
                    idEquipo
            );
        } catch (DataAccessException e) {
            throw traducirError(e);
        }
    }

    private RuntimeException traducirError(DataAccessException e) {

        Throwable causa = e;

        while (causa != null) {

            if (causa instanceof java.sql.SQLException sqlException
                    && "45000".equals(sqlException.getSQLState())) {

                return new ValidacionException(
                        sqlException.getMessage()
                );
            }

            causa = causa.getCause();
        }

        return e;
    }
}