package com.utl.parque_atracciones.Repositories;


import com.utl.parque_atracciones.Models.Atraccion;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.util.List;
import java.util.Optional;

// Utilizamos JdbcTemplate para ejecutar los procedimientos almacenados
@Repository
public class AtraccionRepository {
    private final JdbcTemplate jdbcTemplate;

    public AtraccionRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Atraccion> rowMapper = (rs, rowNum) -> {

        Date fecha = rs.getDate("fecha_apertura");

        return new Atraccion(
                rs.getInt("id_atraccion"),
                rs.getString("nombre"),
                rs.getString("descripcion"),
                rs.getObject("estatura_minima_cm", Integer.class),
                rs.getInt("capacidad"),
                rs.getString("estado"),
                fecha != null ? fecha.toLocalDate() : null,
                rs.getBoolean("activo")
        );
    };

    // CREATE
    public Integer create(Atraccion atraccion) {

        return jdbcTemplate.queryForObject(
                "CALL sp_atraccion_create(?, ?, ?, ?, ?, ?)",
                Integer.class,
                atraccion.nombre(),
                atraccion.descripcion(),
                atraccion.estaturaMinimaCm(),
                atraccion.capacidad(),
                atraccion.estado(),
                atraccion.fechaApertura()
        );
    }

    // GET ALL
    public List<Atraccion> findAll() {

        return jdbcTemplate.query(
                "CALL sp_atraccion_get_all()",
                rowMapper
        );
    }

    // GET BY ID
    public Optional<Atraccion> findById(Integer id) {

        List<Atraccion> resultados = jdbcTemplate.query(
                "CALL sp_atraccion_get_by_id(?)",
                rowMapper,
                id
        );

        return resultados.stream().findFirst();
    }

    // UPDATE
    public void update(Integer id, Atraccion atraccion) {

        jdbcTemplate.update(
                "CALL sp_atraccion_update(?, ?, ?, ?, ?, ?, ?)",
                id,
                atraccion.nombre(),
                atraccion.descripcion(),
                atraccion.estaturaMinimaCm(),
                atraccion.capacidad(),
                atraccion.estado(),
                atraccion.fechaApertura()
        );
    }

    // DELETE LOGICO
    public void delete(Integer id) {

        jdbcTemplate.update(
                "CALL sp_atraccion_delete(?)",
                id
        );
    }
}
