package com.utl.parque_atracciones.Repositories;

import com.utl.parque_atracciones.Exceptions.ValidacionException;
import com.utl.parque_atracciones.Models.Empleado;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public class EmpleadoRepository {

    private final JdbcTemplate jdbc;

    public EmpleadoRepository(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    private final RowMapper<Empleado> mapper = (rs, i) -> new Empleado(
            rs.getInt("id_empleado"),
            rs.getInt("id_persona"),
            rs.getString("nombre"),
            rs.getString("apellido_1"),
            rs.getString("apellido_2"),
            rs.getString("telefono"),
            rs.getString("correo"),
            rs.getInt("id_cargo"),
            rs.getString("cargo"),
            rs.getObject("id_local", Integer.class),        // puede ser null
            rs.getDate("fecha_contratacion").toLocalDate(),
            rs.getBigDecimal("salario"));

    public int crear(Empleado e) {
        try {
            return jdbc.queryForObject("CALL sp_empleado_crear(?,?,?,?,?)", Integer.class,
                    e.idPersona(), e.idCargo(), e.idLocal(), e.fechaContratacion(), e.salario());
        } catch (DataAccessException ex) { throw traducir(ex); }
    }

    public List<Empleado> listar() {
        return jdbc.query("CALL sp_empleado_listar()", mapper);
    }

    public Optional<Empleado> buscarPorId(int id) {
        return jdbc.query("CALL sp_empleado_obtener(?)", mapper, id).stream().findFirst();
    }

    public void actualizar(Empleado e) {
        try {
            jdbc.update("CALL sp_empleado_actualizar(?,?,?,?,?)",
                    e.idEmpleado(), e.idCargo(), e.idLocal(), e.fechaContratacion(), e.salario());
        } catch (DataAccessException ex) { throw traducir(ex); }
    }

    public void eliminar(int id) {          // baja lógica
        try {
            jdbc.update("CALL sp_empleado_eliminar(?)", id);
        } catch (DataAccessException ex) { throw traducir(ex); }
    }

    public void reactivar(int id) {
        try {
            jdbc.update("CALL sp_empleado_reactivar(?)", id);
        } catch (DataAccessException ex) { throw traducir(ex); }
    }

    // Convierte los SIGNAL 45000 de MySQL en ValidacionException
    private RuntimeException traducir(DataAccessException ex) {
        if (ex instanceof DuplicateKeyException) {
            return new ValidacionException("Esa persona ya está registrada como empleado");
        }
        Throwable causa = ex.getMostSpecificCause();
        if (causa instanceof SQLException s && "45000".equals(s.getSQLState())) {
            return new ValidacionException(s.getMessage());
        }
        return ex;
    }
}