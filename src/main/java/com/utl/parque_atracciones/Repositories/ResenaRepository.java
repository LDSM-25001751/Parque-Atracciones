package com.utl.parque_atracciones.Repositories;

import com.utl.parque_atracciones.Exceptions.ValidacionException;
import com.utl.parque_atracciones.Models.Resena;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public class ResenaRepository {

    private final JdbcTemplate jdbc;

    public ResenaRepository(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    private final RowMapper<Resena> mapper = (rs, i) -> new Resena(
            rs.getInt("id_resena"),
            rs.getInt("id_visitante"),
            rs.getObject("id_atraccion", Integer.class),    // puede ser null
            rs.getObject("id_local", Integer.class),        // puede ser null
            rs.getInt("calificacion"),
            rs.getString("comentario"),
            rs.getTimestamp("fecha").toLocalDateTime());

    public int crear(Resena r) {
        try {
            return jdbc.queryForObject("CALL sp_resena_crear(?,?,?,?,?)", Integer.class,
                    r.idVisitante(), r.idAtraccion(), r.idLocal(), r.calificacion(), r.comentario());
        } catch (DataAccessException e) { throw traducir(e); }
    }

    public List<Resena> listar() {
        return jdbc.query("CALL sp_resena_listar()", mapper);
    }

    public Optional<Resena> buscarPorId(int id) {
        return jdbc.query("CALL sp_resena_obtener(?)", mapper, id).stream().findFirst();
    }

    public void actualizar(Resena r) {
        try {
            jdbc.update("CALL sp_resena_actualizar(?,?,?)",
                    r.idResena(), r.calificacion(), r.comentario());
        } catch (DataAccessException e) { throw traducir(e); }
    }

    public void eliminar(int id) {          // baja lógica
        try {
            jdbc.update("CALL sp_resena_eliminar(?)", id);
        } catch (DataAccessException e) { throw traducir(e); }
    }

    // Convierte los SIGNAL 45000 de MySQL en ValidacionException
    private RuntimeException traducir(DataAccessException e) {
        Throwable causa = e.getMostSpecificCause();
        if (causa instanceof SQLException s && "45000".equals(s.getSQLState())) {
            return new ValidacionException(s.getMessage());
        }
        return e;
    }
}