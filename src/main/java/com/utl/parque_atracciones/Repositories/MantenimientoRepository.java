package com.utl.parque_atracciones.Repositories;

import com.utl.parque_atracciones.Models.Mantenimiento;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.util.List;

@Repository
public class MantenimientoRepository {

    private final JdbcTemplate jdbcTemplate;

    public MantenimientoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Mantenimiento> rowMapper = (rs, rowNum) -> {

        Timestamp inicio = rs.getTimestamp("fecha_inicio");
        Timestamp fin = rs.getTimestamp("fecha_fin");

        return new Mantenimiento(
                rs.getInt("id_mantenimiento"),
                (Integer) rs.getObject("id_reporte"),
                rs.getString("tipo"),
                rs.getDate("fecha_programada").toLocalDate(),
                inicio != null ? inicio.toLocalDateTime() : null,
                fin != null ? fin.toLocalDateTime() : null,
                rs.getString("estado"),
                rs.getString("observaciones"),
                rs.getBoolean("activo")
        );
    };

    public Integer create(Mantenimiento mantenimiento) {
        try {
            return jdbcTemplate.queryForObject(
                    "CALL sp_mantenimiento_create(?, ?, ?, ?)",
                    Integer.class,
                    mantenimiento.idReporte(),
                    mantenimiento.tipo(),
                    mantenimiento.fechaProgramada(),
                    mantenimiento.observaciones()
            );
        } catch (DataAccessException e) {
            throw traducirError(e);
        }
    }

    public void update(Integer id, Mantenimiento mantenimiento) {
        try {
            jdbcTemplate.update(
                    "CALL sp_mantenimiento_update(?, ?, ?, ?, ?)",
                    id,
                    mantenimiento.idReporte(),
                    mantenimiento.tipo(),
                    mantenimiento.fechaProgramada(),
                    mantenimiento.observaciones()
            );
        } catch (DataAccessException e) {
            throw traducirError(e);
        }
    }

    public List<Mantenimiento> getAll() {
        try {
            return jdbcTemplate.query(
                    "CALL sp_mantenimiento_get_all()",
                    rowMapper
            );
        } catch (DataAccessException e) {
            throw traducirError(e);
        }
    }

    public Mantenimiento getById(Integer id) {
        try {
            List<Mantenimiento> resultados = jdbcTemplate.query(
                    "CALL sp_mantenimiento_get_by_id(?)",
                    rowMapper,
                    id
            );

            return resultados.isEmpty() ? null : resultados.get(0);

        } catch (DataAccessException e) {
            throw traducirError(e);
        }
    }

    public void delete(Integer id) {
        try {
            jdbcTemplate.update(
                    "CALL sp_mantenimiento_delete(?)",
                    id
            );
        } catch (DataAccessException e) {
            throw traducirError(e);
        }
    }

    public void reactivar(Integer id) {
        try {
            jdbcTemplate.update(
                    "CALL sp_mantenimiento_reactivar(?)",
                    id
            );
        } catch (DataAccessException e) {
            throw traducirError(e);
        }
    }

    public void cambiarEstado(Integer id, String estado) {
        try {
            jdbcTemplate.update(
                    "CALL sp_mantenimiento_cambiar_estado(?, ?)",
                    id,
                    estado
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

                return new com.utl.parque_atracciones.Exceptions.ValidacionException(
                        sqlException.getMessage()
                );
            }

            causa = causa.getCause();
        }

        return e;
    }
}
