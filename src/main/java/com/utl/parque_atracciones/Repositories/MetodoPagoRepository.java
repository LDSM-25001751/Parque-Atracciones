package com.utl.parque_atracciones.Repositories;

import com.utl.parque_atracciones.Models.MetodoPago;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.List;
import java.util.Map;

@Repository
public class MetodoPagoRepository {

    private static final RowMapper<MetodoPago> MAPPER = (rs, i) -> new MetodoPago(
            rs.getInt("id_metodo_pago"), rs.getString("nombre"), rs.getBoolean("activo"));

    private final SimpleJdbcCall crear, listar, obtener, actualizar, desactivar, reactivar;

    public MetodoPagoRepository(DataSource ds) {
        crear = new SimpleJdbcCall(ds).withProcedureName("sp_metodo_pago_crear");
        listar = new SimpleJdbcCall(ds).withProcedureName("sp_metodo_pago_listar")
                .returningResultSet("rs", MAPPER);
        obtener = new SimpleJdbcCall(ds).withProcedureName("sp_metodo_pago_obtener")
                .returningResultSet("rs", MAPPER);
        actualizar = new SimpleJdbcCall(ds).withProcedureName("sp_metodo_pago_actualizar");
        desactivar = new SimpleJdbcCall(ds).withProcedureName("sp_metodo_pago_desactivar");
        reactivar = new SimpleJdbcCall(ds).withProcedureName("sp_metodo_pago_reactivar");
    }

    public int crear(String nombre) {
        Map<String, Object> out = crear.execute(new MapSqlParameterSource("p_nombre", nombre));
        return (Integer) out.get("p_id");
    }

    @SuppressWarnings("unchecked")
    public List<MetodoPago> listar(boolean soloActivos) {
        return (List<MetodoPago>) listar.execute(
                new MapSqlParameterSource("p_solo_activos", soloActivos)).get("rs");
    }

    @SuppressWarnings("unchecked")
    public MetodoPago obtener(int id) {
        List<MetodoPago> rs = (List<MetodoPago>) obtener.execute(
                new MapSqlParameterSource("p_id", id)).get("rs");
        return rs.get(0);   // el SP ya lanzó 5002 si no existía
    }

    public void actualizar(int id, String nombre) {
        actualizar.execute(new MapSqlParameterSource()
                .addValue("p_id", id)
                .addValue("p_nombre", nombre));
    }

    public void desactivar(int id) {
        desactivar.execute(new MapSqlParameterSource("p_id", id));
    }

    public void reactivar(int id) {
        reactivar.execute(new MapSqlParameterSource("p_id", id));
    }
}