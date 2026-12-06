package com.utl.parque_atracciones.Repositories;

import com.utl.parque_atracciones.Exceptions.ValidacionException;
import com.utl.parque_atracciones.Models.Persona;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;


@Repository
public class PersonaRepository {
    private final JdbcTemplate jdbc;

    public PersonaRepository(JdbcTemplate jdbc) {this.jdbc=jdbc;}

    // Convierte cada fila que devuelve MySQL en un objeto Persona

    private final RowMapper<Persona> mapper = (rs, i) -> new Persona(
            rs.getInt("id_persona"),
            rs.getString("nombre"),
            rs.getString("apellido_1"),
            rs.getString("apellido_2"),
            rs.getDate("fecha_nacimiento") != null
                    ?rs.getDate("fecha_nacimiento").toLocalDate() : null,
            rs.getString("genero"),
            rs.getString("telefono"),
            rs.getString("correo"));

    public int crear (Persona p) {
        try {
            return jdbc.queryForObject("CALL sp_persona_crear(?,?,?,?,?,?,?)",
                    Integer.class,p.nombre(), p.apellido1(), p.apellido2(),
                    p.fechaNacimiento(), p.genero(), p.telefono(), p.correo());
        }catch (DataAccessException e) { throw traducir(e);}
    }

    public List<Persona> listar(){
        return jdbc.query("CALL sp_persona_listar()",mapper);
    }

    public Optional<Persona> buscarPorId(int id) {
        return jdbc.query("CALL sp_persona_obtener(?)",mapper,id)
                .stream().findFirst();
    }

    public void actualizar(Persona p) {
        try {
            jdbc.update("CALL sp_persona_actualizar(?,?,?,?,?,?,?,?)",
                    p.idPersona(), p.nombre(), p.apellido1(), p.apellido2(),
                    p.fechaNacimiento(), p.genero(), p.telefono(), p.correo());
        } catch (DataAccessException e) { throw traducir(e); }
    }

    public void eliminar(int id){       // baja logica
        try {
            jdbc.update("CALL sp_persona_eliminar(?)",id);
        }catch (DataAccessException e) { throw traducir(e);}
    }

    public void reactivar(int id){
        try {
            jdbc.update("CALL sp_persona_reactivar(?)",id);
        } catch (DataAccessException e) { throw traducir(e);}
    }

    // Convierte los errores de MySQL (SIGNAL 45000) en ValidacionException
      private RuntimeException traducir(DataAccessException e) {
        if (e instanceof DuplicateKeyException) {
            return new ValidacionException("El telefono o el correo ya existe");
        }
        Throwable cause = e.getMostSpecificCause();
        if (cause instanceof SQLException s && "45000".equals(s.getSQLState())) {
        return  new ValidacionException(s.getMessage());
        }
        return e;

      }
}
