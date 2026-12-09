package com.utl.parque_atracciones.Repositories;

import com.utl.parque_atracciones.Models.Categoria_Espectaculo;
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
public class CategoriaEspectaculoRepository {

    private final JdbcTemplate jdbc;

    public CategoriaEspectaculoRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private final RowMapper<Categoria_Espectaculo> mapper = (rs, rowNum) -> new Categoria_Espectaculo(
            rs.getObject("id_categoria_espectaculo", Integer.class),
            rs.getString("nombre"),
            rs.getString("descripcion"),
            true
    );

    public int crear(Categoria_Espectaculo c) {
        try {
            Integer id = jdbc.queryForObject(
                    "CALL sp_categoria_espectaculo_crear(?, ?)",
                    Integer.class,
                    c.nombre(),
                    c.descripcion()
            );
            return id != null ? id : 0;
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    public List<Categoria_Espectaculo> listar() {
        try {
            return jdbc.query("CALL sp_categoria_espectaculo_listar()", mapper);
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    public Optional<Categoria_Espectaculo> buscarPorId(int id) {
        try {
            List<Categoria_Espectaculo> lista = jdbc.query(
                    "CALL sp_categoria_espectaculo_obtener(?)",
                    mapper,
                    id
            );
            return lista.stream().findFirst();
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    public void actualizar(Categoria_Espectaculo c) {
        try {
            jdbc.update(
                    "CALL sp_categoria_espectaculo_actualizar(?, ?, ?)",
                    c.idCategoriaEspectaculo(),
                    c.nombre(),
                    c.descripcion()
            );
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    public void eliminar(int id) {
        try {
            jdbc.update("CALL sp_categoria_espectaculo_eliminar(?)", id);
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    public void reactivar(int id) {
        try {
            jdbc.update("CALL sp_categoria_espectaculo_reactivar(?)", id);
        } catch (DataAccessException ex) {
            throw traducir(ex);
        }
    }

    private RuntimeException traducir(DataAccessException e) {
        if (e instanceof DuplicateKeyException) {
            return new ValidacionException("Ya existe una categoria con ese nombre");
        }
        Throwable causa = e.getMostSpecificCause();
        if (causa instanceof SQLException s && "45000".equals(s.getSQLState())) {
            return new ValidacionException(s.getMessage());
        }
        return e;
    }
}