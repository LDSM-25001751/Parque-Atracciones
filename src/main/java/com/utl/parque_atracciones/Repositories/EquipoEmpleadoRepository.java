package com.utl.parque_atracciones.Repositories;

import com.utl.parque_atracciones.Exceptions.ValidacionException;
import com.utl.parque_atracciones.Models.EquipoEmpleado;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

// Aqui se implementan las consultas mediante JdbcTemplate
@Repository
public class EquipoEmpleadoRepository {

    private final JdbcTemplate jdbc;

    public EquipoEmpleadoRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    //El RowMapper convierte la fecha de MySQL (java.sql.Date) a Local Date, que es el tipo que utiliza el modelo
    private final RowMapper<EquipoEmpleado> mapper = (rs, rowNum) ->
            new EquipoEmpleado(
                    rs.getObject("id_equipo", Integer.class),
                    rs.getObject("id_empleado", Integer.class),
                    rs.getDate("fecha_asignacion").toLocalDate(),
                    rs.getBoolean("activo")
            );

    // CREATE
    public EquipoEmpleado create(EquipoEmpleado asignacion) {
        try {
            return jdbc.queryForObject(
                    "CALL sp_equipo_empleado_create(?, ?, ?)",
                    mapper,
                    asignacion.idEquipo(),
                    asignacion.idEmpleado(),
                    asignacion.fechaAsignacion()
            );
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    // GET ALL
    public List<EquipoEmpleado> findAll() {
        try {
            return jdbc.query(
                    "CALL sp_equipo_empleado_get_all()",
                    mapper
            );
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    // GET BY ID COMPUESTO
    public Optional<EquipoEmpleado> findById(
            Integer idEquipo,
            Integer idEmpleado) {

        try {
            return jdbc.query(
                    "CALL sp_equipo_empleado_get_by_id(?, ?)",
                    mapper,
                    idEquipo,
                    idEmpleado
            ).stream().findFirst();

        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    // UPDATE
    public void update(
            Integer idEquipo,
            Integer idEmpleado,
            EquipoEmpleado asignacion) {

        try {
            jdbc.update(
                    "CALL sp_equipo_empleado_update(?, ?, ?)",
                    idEquipo,
                    idEmpleado,
                    asignacion.fechaAsignacion()
            );
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    // DELETE LOGICO
    public void delete(Integer idEquipo, Integer idEmpleado) {
        try {
            jdbc.update(
                    "CALL sp_equipo_empleado_delete(?, ?)",
                    idEquipo,
                    idEmpleado
            );
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    // REACTIVAR
    public void reactivar(Integer idEquipo, Integer idEmpleado) {
        try {
            jdbc.update(
                    "CALL sp_equipo_empleado_reactivar(?, ?)",
                    idEquipo,
                    idEmpleado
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