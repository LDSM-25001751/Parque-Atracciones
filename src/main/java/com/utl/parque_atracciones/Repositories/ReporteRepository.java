package com.utl.parque_atracciones.Repositories;

import com.utl.parque_atracciones.DTOs.ReporteMantenimientoResponseDTO;
import com.utl.parque_atracciones.DTOs.ReporteResumenDTO;
import com.utl.parque_atracciones.Exceptions.ValidacionException;
import com.utl.parque_atracciones.Models.Reporte;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public class ReporteRepository {

    private final JdbcTemplate jdbc;

    public ReporteRepository(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    private final RowMapper<Reporte> mapper = (rs, i) -> new Reporte(
            rs.getInt("id_reporte"),
            rs.getInt("id_tipo_reporte"),
            rs.getString("tipo_reporte"),
            rs.getInt("id_empleado"),
            rs.getInt("id_atraccion"),
            rs.getString("descripcion"),
            rs.getTimestamp("fecha_hora").toLocalDateTime(),
            rs.getString("estado"));

    public int crear(Reporte r) {
        try {
            return jdbc.queryForObject("CALL sp_reporte_crear(?,?,?,?)", Integer.class,
                    r.idTipoReporte(), r.idEmpleado(), r.idAtraccion(), r.descripcion());
        } catch (DataAccessException e) { throw traducir(e); }
    }

    public List<Reporte> listar() {
        return jdbc.query("CALL sp_reporte_listar()", mapper);
    }

    public Optional<Reporte> buscarPorId(int id) {
        return jdbc.query("CALL sp_reporte_obtener(?)", mapper, id).stream().findFirst();
    }

    public void actualizar(Reporte r) {
        try {
            jdbc.update("CALL sp_reporte_actualizar(?,?,?,?)",
                    r.idReporte(), r.idTipoReporte(), r.descripcion(), r.estado());
        } catch (DataAccessException e) { throw traducir(e); }
    }

    public void eliminar(int id) {          // baja lógica
        try {
            jdbc.update("CALL sp_reporte_eliminar(?)", id);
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



    public List<ReporteMantenimientoResponseDTO> getMantenimientos(Integer idReporte) {

        try {
            return jdbc.query(
                    "CALL sp_reporte_get_mantenimientos(?)",
                    (rs, rowNum) -> {

                        java.sql.Timestamp inicio =
                                rs.getTimestamp("fecha_inicio");

                        java.sql.Timestamp fin =
                                rs.getTimestamp("fecha_fin");

                        return new ReporteMantenimientoResponseDTO(
                                rs.getInt("id_mantenimiento"),
                                rs.getString("tipo"),
                                rs.getDate("fecha_programada").toLocalDate(),
                                inicio != null ? inicio.toLocalDateTime() : null,
                                fin != null ? fin.toLocalDateTime() : null,
                                rs.getString("estado"),
                                rs.getString("observaciones")
                        );
                    },
                    idReporte
            );

        } catch (org.springframework.dao.DataAccessException e) {
            throw traducir(e);
        }
    }


    public List<ReporteResumenDTO> getAllConMantenimientos() {

        try {
            return jdbc.query(
                    "CALL sp_reporte_get_all_con_mantenimientos()",
                    (rs, rowNum) -> {

                        java.sql.Timestamp fecha =
                                rs.getTimestamp("fecha_hora");

                        return new ReporteResumenDTO(
                                rs.getInt("id_reporte"),
                                rs.getInt("id_tipo_reporte"),
                                rs.getInt("id_empleado"),
                                rs.getInt("id_atraccion"),
                                rs.getString("descripcion"),
                                fecha != null ? fecha.toLocalDateTime() : null,
                                rs.getString("estado"),
                                rs.getInt("total_mantenimientos")
                        );
                    }
            );

        } catch (org.springframework.dao.DataAccessException e) {
            throw traducir(e);
        }
    }
}