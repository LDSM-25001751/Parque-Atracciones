package com.utl.parque_atracciones.Repositories;

import com.utl.parque_atracciones.Models.LocalProducto;
import com.utl.parque_atracciones.Exceptions.ValidacionException;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

// LocalProductoRepository es el puente directo entre Java y la tabla en MySQL que define qué productos
// vende cada local, junto con el precio y el stock específicos de ese local.

@Repository
public class LocalProductoRepository {

    private final JdbcTemplate jdbc;

    public LocalProductoRepository(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    private final RowMapper<LocalProducto> mapper = (rs, i) -> new LocalProducto(
            rs.getInt("id_local"),
            rs.getString("local"),
            rs.getInt("id_producto"),
            rs.getString("producto"),
            rs.getBigDecimal("precio"),
            rs.getInt("stock")
    );

    // La clave es compuesta (id_local, id_producto), así que el SP no devuelve un id
    public void crear(LocalProducto lp) {
        try {
            jdbc.update("CALL sp_local_producto_crear(?,?,?,?)",
                    lp.idLocal(), lp.idProducto(), lp.precio(), lp.stock()
            );
        } catch (DataAccessException e) { throw traducir(e); }
    }

    public List<LocalProducto> listarPorLocal(int idLocal) {
        return jdbc.query("CALL sp_local_producto_listar(?)", mapper, idLocal);
    }

    public Optional<LocalProducto> buscarPorId(int idLocal, int idProducto) {
        return jdbc.query("CALL sp_local_producto_obtener(?,?)", mapper, idLocal, idProducto)
                .stream().findFirst();
    }

    public void actualizarPrecio(int idLocal, int idProducto, java.math.BigDecimal precio) {
        try {
            jdbc.update("CALL sp_local_producto_actualizar(?,?,?)", idLocal, idProducto, precio);
        } catch (DataAccessException e) { throw traducir(e); }
    }

    public void ajustarStock(int idLocal, int idProducto, int delta) {
        try {
            jdbc.update("CALL sp_local_producto_ajustar_stock(?,?,?)", idLocal, idProducto, delta);
        } catch (DataAccessException e) { throw traducir(e); }
    }

    public void eliminar(int idLocal, int idProducto) {     // baja lógica
        try {
            jdbc.update("CALL sp_local_producto_eliminar(?,?)", idLocal, idProducto);
        } catch (DataAccessException e) { throw traducir(e); }
    }

    public void reactivar(int idLocal, int idProducto) {
        try {
            jdbc.update("CALL sp_local_producto_reactivar(?,?)", idLocal, idProducto);
        } catch (DataAccessException e) { throw traducir(e); }
    }

    private RuntimeException traducir(DataAccessException e) {
        if (e instanceof DuplicateKeyException) {
            return new ValidacionException("Ese producto ya se vende en el local");
        }
        Throwable causa = e.getMostSpecificCause();
        if (causa instanceof SQLException s && "45000".equals(s.getSQLState())) {
            return new ValidacionException(s.getMessage());
        }
        return e;
    }
}
