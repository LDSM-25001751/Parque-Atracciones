package com.utl.parque_atracciones.Repositories;

import com.utl.parque_atracciones.DTOs.Espectaculo;
import com.utl.parque_atracciones.Exceptions.ValidacionException;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.SQLException;
import java.sql.Time;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Repository
public class EspectaculoRepository {

    private final JdbcTemplate jdbc;

    public EspectaculoRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private final RowMapper<Espectaculo> mapper = (rs, rowNum) -> {
        Time horaSql = rs.getTime("hora_inicio");
        LocalTime hora = horaSql != null ? horaSql.toLocalTime() : null;

        return new Espectaculo(
                rs.getObject("id_espectaculo", Integer.class),
                rs.getObject("id_categoria_espectaculo", Integer.class),
                rs.getString("nombre"),
                rs.getString("descripcion"),
                rs.getObject("duracion_min", Integer.class),
                rs.getString("zona"),
                hora,
                rs.getObject("activo", Boolean.class)
        );
    };

    public int crear(Espectaculo e) {
        try {
            Time horaSql = e.horaInicio() != null ? Time.valueOf(e.horaInicio()) : null;
            Integer id = jdbc.queryForObject(
                    "CALL sp_espectaculo_crear(?, ?, ?, ?, ?, ?)",
                    Integer.class,
                    e.idCategoriaEspectaculo(),
                    e.nombre(),
                    e.descripcion(),
                    e.duracionMin(),
                    e.zona(),
                    horaSql
            );
            return id != null ? id : 0;
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    public List<Espectaculo> listar() {
        try {
            return jdbc.query("CALL sp_espectaculo_listar()", mapper);
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    public Optional<Espectaculo> buscarPorId(int id) {
        try {
            return jdbc.query("CALL sp_espectaculo_obtener(?)", mapper, id).stream().findFirst();
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    public void actualizar(Espectaculo e) {
        try {
            Time horaSql = e.horaInicio() != null ? Time.valueOf(e.horaInicio()) : null;
            jdbc.update(
                    "CALL sp_espectaculo_actualizar(?, ?, ?, ?, ?, ?, ?)",
                    e.idEspectaculo(),
                    e.idCategoriaEspectaculo(),
                    e.nombre(),
                    e.descripcion(),
                    e.duracionMin(),
                    e.zona(),
                    horaSql
            );
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    public void eliminar(int id) {
        try {
            jdbc.update("CALL sp_espectaculo_eliminar(?)", id);
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    public void reactivar(int id) {
        try {
            jdbc.update("CALL sp_espectaculo_reactivar(?)", id);
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    private RuntimeException traducir(DataAccessException e) {
        if (e instanceof DuplicateKeyException) {
            return new ValidacionException("Ya existe un espectaculo con esos datos unicos");
        }
        Throwable causa = e.getMostSpecificCause();
        if (causa instanceof SQLException s && "45000".equals(s.getSQLState())) {
            return new ValidacionException(s.getMessage());
        }
        return e;
    }
}