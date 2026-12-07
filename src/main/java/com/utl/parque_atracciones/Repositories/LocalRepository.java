package com.utl.parque_atracciones.Repositories;

import com.utl.parque_atracciones.Models.Local;
import com.utl.parque_atracciones.Exceptions.ValidacionException;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import java.sql.Time;
import java.time.LocalTime;

//Esta clase es el puente directo entre el código Java y las tablas de locales.
// Realiza lo siguiente: Ejecuta operaciones CRUD vía stored procedures, transforma filas
// en objetos y traduce errores de base de datos.

@Repository
public class LocalRepository {

    private final JdbcTemplate jdbc;

    public LocalRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private final RowMapper<Local> mapper = (rs, i) -> {
        Time apertura = rs.getTime("hora_apertura");
        Time cierre = rs.getTime("hora_cierre");
        return new Local(
                rs.getInt("id_local"),
                rs.getString("nombre"),
                rs.getString("tipo"),
                rs.getString("zona"),
                apertura != null ? apertura.toLocalTime() : null,
                cierre != null ? cierre.toLocalTime() : null
        );
    };

    private static Time aTime(LocalTime t) {
        return t != null ? Time.valueOf(t) : null;
    }

    public int crear(Local l) {
        try {
            return jdbc.queryForObject("CALL sp_locales_crear(?,?,?,?,?)", Integer.class,
                    l.nombre(), l.tipo(), l.zona(), aTime(l.horaApertura()), aTime(l.horaCierre()));
        } catch (DataAccessException e) { throw traducir(e); }
    }

    public List<Local> listar() {
        return jdbc.query("CALL sp_locales_listar()", mapper);
    }

    public Optional<Local> buscarPorId(int id) {
        return jdbc.query("CALL sp_locales_obtener(?)", mapper, id).stream().findFirst();
    }

    public void actualizar(Local l) {
        try {
            jdbc.update("CALL sp_locales_actualizar(?,?,?,?,?,?)",
                    l.idLocal(), l.nombre(), l.tipo(), l.zona(),
                    aTime(l.horaApertura()), aTime(l.horaCierre()));
        } catch (DataAccessException e) { throw traducir(e); }
    }

    public void eliminar(int id) {          // eliminación lógica
        try {
            jdbc.update("CALL sp_locales_eliminar(?)", id);
        } catch (DataAccessException e) { throw traducir(e); }
    }

    public void reactivar(int id) {
        try {
            jdbc.update("CALL sp_locales_reactivar(?)", id);
        } catch (DataAccessException e) { throw traducir(e); }
    }

    private RuntimeException traducir(DataAccessException e) {
        if (e instanceof DuplicateKeyException) {
            return new ValidacionException("Ya existe un local con esos datos");
        }
        Throwable causa = e.getMostSpecificCause();
        if (causa instanceof SQLException s && "45000".equals(s.getSQLState())) {
            return new ValidacionException(s.getMessage());
        }
        return e;
    }
}