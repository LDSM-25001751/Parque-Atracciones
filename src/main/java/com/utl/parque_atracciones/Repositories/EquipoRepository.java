package com.utl.parque_atracciones.Repositories;

import com.utl.parque_atracciones.Exceptions.ValidacionException;
import com.utl.parque_atracciones.Models.Equipo;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public class EquipoRepository {

    private final JdbcTemplate jdbc;

    public EquipoRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private final RowMapper<Equipo> mapper = (rs, rowNum) ->
            new Equipo(
                    rs.getObject("id_equipo", Integer.class),
                    rs.getObject("id_atraccion", Integer.class),
                    rs.getString("nombre"),
                    rs.getString("descripcion"),
                    rs.getBoolean("activo")
            );

    // CREATE
    public Integer create(Equipo equipo) {
        try {
            return jdbc.queryForObject(
                    "CALL sp_equipo_create(?, ?, ?)",
                    Integer.class,
                    equipo.idAtraccion(),
                    equipo.nombre(),
                    equipo.descripcion()
            );
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    // GET ALL
    public List<Equipo> findAll() {
        try {
            return jdbc.query(
                    "CALL sp_equipo_get_all()",
                    mapper
            );
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    // GET BY ID
    public Optional<Equipo> findById(Integer id) {
        try {
            return jdbc.query(
                    "CALL sp_equipo_get_by_id(?)",
                    mapper,
                    id
            ).stream().findFirst();
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    // UPDATE
    public void update(Integer id, Equipo equipo) {
        try {
            jdbc.update(
                    "CALL sp_equipo_update(?, ?, ?, ?)",
                    id,
                    equipo.idAtraccion(),
                    equipo.nombre(),
                    equipo.descripcion()
            );
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    // DELETE LOGICO
    public void delete(Integer id) {
        try {
            jdbc.update(
                    "CALL sp_equipo_delete(?)",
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
                    "CALL sp_equipo_reactivar(?)",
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
