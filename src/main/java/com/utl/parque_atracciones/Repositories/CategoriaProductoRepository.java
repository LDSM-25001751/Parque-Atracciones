package com.utl.parque_atracciones.Repositories;


import com.utl.parque_atracciones.Models.CategoriaProducto;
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
public class CategoriaProductoRepository {

    private final JdbcTemplate jdbc;

    public CategoriaProductoRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private final RowMapper<CategoriaProducto> mapper = (rs, i) -> new CategoriaProducto(
        rs.getInt("id_categoria_producto"),
        rs.getString("nombre"),
        rs.getString("descripcion")
     );

    public int crear(CategoriaProducto categoria) {
        try {
            return jdbc.queryForObject("Call sp_categoria_producto_crear(?,?)", Integer.class,
                    categoria.nombre(), categoria.descripcion()
            );
        }
        catch (DataAccessException e) {
            throw traducir (e);
        }
    }

    public List<CategoriaProducto> listar() {
        return jdbc.query("CALL sp_categoria_producto_listar()", mapper);
    }

    public Optional<CategoriaProducto> buscarPorId(int id) {
        return jdbc.query("CALL sp_categoria_producto_obtener(?)", mapper, id).stream().findFirst();
    }

    public void actualizar(CategoriaProducto categoria) {
        try {
            jdbc.update("CALL sp_categoria_producto_actualizar(?,?,?)",
                    categoria.idCategoriaProducto(), categoria.nombre(), categoria.descripcion()
            );
        }
        catch (DataAccessException e) {
            throw traducir(e);
        }
    }

    public void eliminar(int id) {                 // eliminación lógica
        try {
            jdbc.update("CALL sp_categoria_producto_eliminar(?)", id);
        }
        catch (DataAccessException e) {
            throw traducir(e);
        }
    }

    public void reactivar(int id) {
        try {
            jdbc.update("CALL sp_categoria_producto_reactivar(?)", id);
        }
        catch (DataAccessException e) {
            throw traducir(e);
        }
    }

    private RuntimeException traducir(DataAccessException e) {
        if (e instanceof DuplicateKeyException) {
            return new ValidacionException("Ya existe una categoría con ese nombre.");
        }
        Throwable causa = e.getMostSpecificCause();
        if (causa instanceof SQLException s && "45000".equals(s.getSQLState())) {
            return new ValidacionException(s.getMessage());
        }
        return e;
    }
}