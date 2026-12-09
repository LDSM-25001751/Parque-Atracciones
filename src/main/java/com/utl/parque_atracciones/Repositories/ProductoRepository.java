package com.utl.parque_atracciones.Repositories;

import com.utl.parque_atracciones.Models.Producto;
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
public class ProductoRepository {

    private final JdbcTemplate jdbc;

    public ProductoRepository(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    private final RowMapper<Producto> mapper = (rs, i) -> new Producto(
            rs.getInt("id_producto"),
            rs.getInt("id_categoria_producto"),
            rs.getString("categoria"),
            rs.getString("nombre"),
            rs.getString("descripcion"),
            rs.getBigDecimal("precio_base"));

    public int crear(Producto p) {
        try {
            return jdbc.queryForObject("CALL sp_producto_crear(?,?,?,?)", Integer.class,
                    p.idCategoriaProducto(), p.nombre(), p.descripcion(), p.precioBase());
        } catch (DataAccessException e) { throw traducir(e); }
    }

    public List<Producto> listar() {
        return jdbc.query("CALL sp_producto_listar()", mapper);
    }

    public Optional<Producto> buscarPorId(int id) {
        return jdbc.query("CALL sp_producto_obtener(?)", mapper, id).stream().findFirst();
    }

    public void actualizar(Producto p) {
        try {
            jdbc.update("CALL sp_producto_actualizar(?,?,?,?,?)",
                    p.idProducto(), p.idCategoriaProducto(), p.nombre(), p.descripcion(), p.precioBase());
        } catch (DataAccessException e) { throw traducir(e); }
    }

    public void eliminar(int id) {          // baja lógica
        try {
            jdbc.update("CALL sp_producto_eliminar(?)", id);
        } catch (DataAccessException e) { throw traducir(e); }
    }

    public void reactivar(int id) {
        try {
            jdbc.update("CALL sp_producto_reactivar(?)", id);
        } catch (DataAccessException e) { throw traducir(e); }
    }

    private RuntimeException traducir(DataAccessException e) {
        if (e instanceof DuplicateKeyException) {
            return new ValidacionException("Ya existe un producto con esos datos");
        }
        Throwable causa = e.getMostSpecificCause();
        if (causa instanceof SQLException s && "45000".equals(s.getSQLState())) {
            return new ValidacionException(s.getMessage());
        }
        return e;
    }
}
