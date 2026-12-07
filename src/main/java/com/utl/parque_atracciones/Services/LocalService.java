package com.utl.parque_atracciones.Services;

import com.utl.parque_atracciones.DTOs.LocalDTO;
import com.utl.parque_atracciones.Exceptions.RecursoNoEncontradoException;
import com.utl.parque_atracciones.Models.Local;
import com.utl.parque_atracciones.Repositories.LocalRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Capa intermedia entre el Controller y el Repository para un establecimiento del parque donde se realizan ventas.
// Convierte entre DTO y Model, comprueba que el local exista antes de actualizar o eliminar y, después de
// cada cambio, vuelve a consultar el registro para devolver el dato ya actualizado.

@Service
public class LocalService {

    private final LocalRepository repo;

    public LocalService(LocalRepository repo) { this.repo = repo; }

    public LocalDTO crear(LocalDTO dto) {
        int id = repo.crear(aModelo(null, dto));
        return obtener(id);
    }

    public List<LocalDTO> listar() {
        return repo.listar().stream().map(this::aDTO).toList();
    }

    public LocalDTO obtener(int id) {
        return repo.buscarPorId(id).map(this::aDTO).orElseThrow(() ->
                new RecursoNoEncontradoException("No existe el local con id " + id));
    }

    public LocalDTO actualizar(int id, LocalDTO dto) {
        obtener(id);
        repo.actualizar(aModelo(id, dto));
        return obtener(id);
    }

    public void eliminar(int id) {
        obtener(id);
        repo.eliminar(id);                  // el SP revisa que no tenga empleados ni productos activos
    }

    public LocalDTO reactivar(int id) {
        repo.reactivar(id);
        return obtener(id);
    }

    private Local aModelo(Integer id, LocalDTO d) {
        return new Local(id, d.nombre(), d.tipo(), d.zona(), d.horaApertura(), d.horaCierre());
    }

    private LocalDTO aDTO(Local l) {
        return new LocalDTO(l.idLocal(), l.nombre(), l.tipo(), l.zona(), l.horaApertura(), l.horaCierre());
    }
}
