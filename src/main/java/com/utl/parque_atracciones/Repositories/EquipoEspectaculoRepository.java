package com.utl.parque_atracciones.Repositories;

import com.utl.parque_atracciones.Exceptions.ValidacionException;
import com.utl.parque_atracciones.Models.Equipo_Espectaculo;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public class EquipoEspectaculoRepository {

    private final JdbcTemplate jdbc;

    public EquipoEspectaculoRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private final RowMapper<Equipo_Espectaculo> mapper = (rs, rowNum) -> new Equipo_Espectaculo(
            rs.getObject("id_equipo_espectaculo", Integer.class),
            rs.getObject("id_espectaculo", Integer.class),
            rs.getString("nombre"),
            true
    );

    public int crear(Equipo_Espectaculo e) {
        try {
            Integer id = jdbc.queryForObject(
                    "CALL sp_equipo_espectaculo_crear(?, ?)",
                    Integer.class,
                    e.idEspectaculo(),
                    e.nombre()
            );
            return id != null ? id : 0;
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    public List<Equipo_Espectaculo> listar() {
        try {
            return jdbc.query("CALL sp_equipo_espectaculo_listar()", mapper);
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    public Optional<Equipo_Espectaculo> buscarPorId(int id) {
        try {
            return jdbc.query("CALL sp_equipo_espectaculo_obtener(?)", mapper, id).stream().findFirst();
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    public void actualizar(Equipo_Espectaculo e) {
        try {
            jdbc.update(
                    "CALL sp_equipo_espectaculo_actualizar(?, ?, ?)",
                    e.idEquipoEspectaculo(),
                    e.idEspectaculo(),
                    e.nombre()
            );
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    public void eliminar(int id) {
        try {
            jdbc.update("CALL sp_equipo_espectaculo_eliminar(?)", id);
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    public void reactivar(int id) {
        try {
            jdbc.update("CALL sp_equipo_espectaculo_reactivar(?)", id);
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    private RuntimeException traducir(DataAccessException e) {
        if (e instanceof DuplicateKeyException) {
            return new ValidacionException("Ya existe un equipo de espectaculo con esos datos unicos");
        }
        Throwable causa = e.getMostSpecificCause();
        if (causa instanceof SQLException s && "45000".equals(s.getSQLState())) {
            return new ValidacionException(s.getMessage());
        }
        return e;
    }
}