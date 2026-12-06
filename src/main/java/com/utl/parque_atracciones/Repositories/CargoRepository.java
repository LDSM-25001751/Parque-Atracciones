package com.utl.parque_atracciones.Repositories;

import com.utl.parque_atracciones.DTOs.CargoDTO;
import com.utl.parque_atracciones.Exceptions.ValidacionException;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
@Repository
public class CargoRepository {

    private final JdbcTemplate jdbc;

    public CargoRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private final RowMapper<CargoDTO> mapper = (rs, i) -> new CargoDTO(
            rs.getInt("id_cargo"),
            rs.getString("nombre"),
            rs.getString("descripcion"));

    public int crear(CargoDTO c) {
        try {
            return jdbc.queryForObject("CALL sp_cargo_crear(?,?)", Integer.class,
                    c.nombre(), c.descripcion());
        } catch (DataAccessException e) {
            throw traducir(e);
        }
    }

    public List<CargoDTO> listar() {
        return jdbc.query("CALL sp_cargo_listar()", mapper);
    }

    public Optional<CargoDTO> buscarPorId(int id) {
        return jdbc.query("CALL sp_cargo_obtener(?)", mapper, id).stream().findFirst();
    }

    public void actualizar(CargoDTO c) {
        try {
            jdbc.update("CALL sp_cargo_actualizar(?,?,?)",
                    c.idCargo(), c.nombre(), c.descripcion());
        } catch (DataAccessException e) {
            throw traducir(e);
        }
    }

    public void eliminar(int id) {     //baja logica
        try {
            jdbc.update("CALL sp_cargo_eliminar(?)", id);
        } catch (DataAccessException e) {
            throw traducir(e);
        }
    }

    public void reactivar(int id) {
        try {
            jdbc.update("CALL sp_cargo_reactivar(?)", id);
        } catch (DataAccessException e) {
            throw traducir(e);
        }
    }

    private RuntimeException traducir(DataAccessException e) {
        if (e instanceof DuplicateKeyException) {
            return new ValidacionException("Ya existe un cargo con ese nombre");
        }
        Throwable causa = e.getMostSpecificCause();
        if (causa instanceof SQLException s && "45000".equals(s.getSQLState())) {
            return new ValidacionException(s.getMessage());
        }
        return e;

    }
}
