
package com.utl.parque_atracciones.Repositories;

import com.utl.parque_atracciones.Exceptions.ValidacionException;
import com.utl.parque_atracciones.Models.Visitante;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public class VisitanteRepository {

    private final JdbcTemplate jdbc;

    public VisitanteRepository(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    private final RowMapper<Visitante> mapper = (rs, i) -> new Visitante(
            rs.getInt("id_visitante"),
            rs.getInt("id_persona"),
            rs.getString("nombre"),
            rs.getString("apellido_1"),
            rs.getString("apellido_2"),
            rs.getString("telefono"),
            rs.getString("correo"),
            rs.getDate("fecha_registro").toLocalDate(),
            rs.getObject("estatura_cm", Integer.class));   // puede ser null

    public int crear(Visitante v) {
        try {
            return jdbc.queryForObject("CALL sp_visitante_crear(?,?)", Integer.class,
                    v.idPersona(), v.estaturaCm());
        } catch (DataAccessException e) { throw traducir(e); }
    }

    public List<Visitante> listar() {
        return jdbc.query("CALL sp_visitante_listar()", mapper);
    }

    public Optional<Visitante> buscarPorId(int id) {
        return jdbc.query("CALL sp_visitante_obtener(?)", mapper, id).stream().findFirst();
    }

    public void actualizar(Visitante v) {
        try {
            jdbc.update("CALL sp_visitante_actualizar(?,?)", v.idVisitante(), v.estaturaCm());
        } catch (DataAccessException e) { throw traducir(e); }
    }

    public void eliminar(int id) {          // baja lógica
        try {
            jdbc.update("CALL sp_visitante_eliminar(?)", id);
        } catch (DataAccessException e) { throw traducir(e); }
    }

    public void reactivar(int id) {
        try {
            jdbc.update("CALL sp_visitante_reactivar(?)", id);
        } catch (DataAccessException e) { throw traducir(e); }
    }

    // Convierte los SIGNAL 45000 de MySQL en ValidacionException
    private RuntimeException traducir(DataAccessException e) {
        if (e instanceof DuplicateKeyException) {
            return new ValidacionException("Esa persona ya está registrada como visitante");
        }
        Throwable causa = e.getMostSpecificCause();
        if (causa instanceof SQLException s && "45000".equals(s.getSQLState())) {
            return new ValidacionException(s.getMessage());
        }
        return e;
    }
}