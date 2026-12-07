package com.utl.parque_atracciones.Repositories;

import com.utl.parque_atracciones.Exceptions.ValidacionException;
import com.utl.parque_atracciones.Models.Equipo_Espectaculo_Empleado;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public class EquipoEspectaculoEmpleadoRepository {

    private final JdbcTemplate jdbc;

    public EquipoEspectaculoEmpleadoRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private final RowMapper<Equipo_Espectaculo_Empleado> mapper = (rs, _) -> new Equipo_Espectaculo_Empleado(
            rs.getObject("id_equipo_espectaculo", Integer.class),
            rs.getObject("id_empleado", Integer.class),
            rs.getString("rol"),
            true
    );

    public void crear(Equipo_Espectaculo_Empleado e) {
        try {
            jdbc.update(
                    "CALL sp_equipo_espectaculo_empleado_crear(?, ?, ?)",
                    e.idEquipoEspectaculo(),
                    e.idEmpleado(),
                    e.rol()
            );
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    public List<Equipo_Espectaculo_Empleado> listar() {
        try {
            return jdbc.query("CALL sp_equipo_espectaculo_empleado_listar()", mapper);
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    public Optional<Equipo_Espectaculo_Empleado> buscarPorId(int idEquipoEspectaculo, int idEmpleado) {
        try {
            return jdbc.query(
                    "CALL sp_equipo_espectaculo_empleado_obtener(?, ?)",
                    mapper,
                    idEquipoEspectaculo,
                    idEmpleado
            ).stream().findFirst();
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    public void actualizar(Equipo_Espectaculo_Empleado e) {
        try {
            jdbc.update(
                    "CALL sp_equipo_espectaculo_empleado_actualizar(?, ?, ?)",
                    e.idEquipoEspectaculo(),
                    e.idEmpleado(),
                    e.rol()
            );
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    public void eliminar(int idEquipoEspectaculo, int idEmpleado) {
        try {
            jdbc.update(
                    "CALL sp_equipo_espectaculo_empleado_eliminar(?, ?)",
                    idEquipoEspectaculo,
                    idEmpleado
            );
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    public void reactivar(int idEquipoEspectaculo, int idEmpleado) {
        try {
            jdbc.update(
                    "CALL sp_equipo_espectaculo_empleado_reactivar(?, ?)",
                    idEquipoEspectaculo,
                    idEmpleado
            );
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    private RuntimeException traducir(DataAccessException e) {
        if (e instanceof DuplicateKeyException) {
            return new ValidacionException("El empleado ya esta asignado a ese equipo de espectaculo");
        }
        Throwable causa = e.getMostSpecificCause();
        if (causa instanceof SQLException s && "45000".equals(s.getSQLState())) {
            return new ValidacionException(s.getMessage());
        }
        return e;
    }
}