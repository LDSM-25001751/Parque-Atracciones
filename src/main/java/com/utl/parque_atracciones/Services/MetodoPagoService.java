package com.utl.parque_atracciones.Services;

import com.utl.parque_atracciones.DTOs.MetodoPagoRequest;
import com.utl.parque_atracciones.Models.MetodoPago;
import com.utl.parque_atracciones.Repositories.MetodoPagoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MetodoPagoService {

    private final MetodoPagoRepository repo;

    public MetodoPagoService(MetodoPagoRepository repo) { this.repo = repo; }

    public MetodoPago crear(MetodoPagoRequest req) {
        int id = repo.crear(req.nombre());
        return repo.obtener(id);
    }

    public List<MetodoPago> listar(boolean soloActivos) { return repo.listar(soloActivos); }

    public MetodoPago obtener(int id) { return repo.obtener(id); }

    public MetodoPago actualizar(int id, MetodoPagoRequest req) {
        repo.actualizar(id, req.nombre());
        return repo.obtener(id);
    }

    public void desactivar(int id) { repo.desactivar(id); }

    public MetodoPago reactivar(int id) {
        repo.reactivar(id);
        return repo.obtener(id);
    }
}