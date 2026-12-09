
package com.utl.parque_atracciones.Services;

import com.utl.parque_atracciones.DTOs.CargoDTO;
import com.utl.parque_atracciones.Exceptions.RecursoNoEncontradoException;
import com.utl.parque_atracciones.Models.Cargo;
import com.utl.parque_atracciones.Repositories.CargoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CargoService {

    private final CargoRepository repo;

    public CargoService(CargoRepository repo) { this.repo = repo; }

    public CargoDTO crear(CargoDTO dto) {
        int id = repo.crear(aModelo(null, dto));
        return obtener(id);
    }

    public List<CargoDTO> listar() {
        return repo.listar().stream().map(this::aDTO).toList();
    }

    public CargoDTO obtener(int id) {
        return repo.buscarPorId(id).map(this::aDTO).orElseThrow(() ->
                new RecursoNoEncontradoException("No existe el cargo con id " + id));
    }

    public CargoDTO actualizar(int id, CargoDTO dto) {
        obtener(id);                    // falla si no existe o está dado de baja
        repo.actualizar(aModelo(id, dto));
        return obtener(id);
    }

    public void eliminar(int id) {
        obtener(id);
        repo.eliminar(id);              // el SP valida que no haya empleados activos con este cargo
    }

    public CargoDTO reactivar(int id) {
        repo.reactivar(id);
        return obtener(id);
    }

    private Cargo aModelo(Integer id, CargoDTO d) {
        return new Cargo(id, d.nombre(), d.descripcion());
    }

    private CargoDTO aDTO(Cargo c) {
        return new CargoDTO(c.idCargo(), c.nombre(), c.descripcion());
    }
}

