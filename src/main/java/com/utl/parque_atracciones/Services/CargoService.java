package com.utl.parque_atracciones.Services;

import com.utl.parque_atracciones.DTOs.CargoDTO;
import com.utl.parque_atracciones.Exceptions.RecursoNoEncontradoException;
import com.utl.parque_atracciones.Exceptions.ValidacionException;
import com.utl.parque_atracciones.Repositories.CargoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CargoService {

    private final CargoRepository repo;

    public CargoService(CargoRepository repo) {this.repo = repo;}

    public int crear(CargoDTO c){
        CargoDTO limpio = normalizar(c);
        validar(limpio);
        return repo.crear(limpio);
    }

    public List<CargoDTO> listar(){ return repo.listar();}

    public CargoDTO obtener(int id){
        return repo.buscarPorId(id).orElseThrow(() ->
                new RecursoNoEncontradoException("No existe el cargo con id " +id));
    }

    public void actualizar(CargoDTO c){
        obtener(c.idCargo());
        CargoDTO limpio = normalizar(c);
        validar(limpio);
        repo.actualizar(limpio);
    }

    public void eliminar(int id){
        obtener(id);
        repo.eliminar(id);
    }

    public void reactivar(int id){
        repo.reactivar(id);
    }

    private CargoDTO normalizar(CargoDTO c){
        return new CargoDTO(c.idCargo(), limpiar(c.nombre()),limpiar(c.descripcion()));
    }
    private String limpiar(String s){
        if(s == null) return null;
        String t = s.trim();
        return t.isEmpty() ? null : t;
    }

    private void validar(CargoDTO c){
        if (c.nombre() == null)
            throw new ValidacionException("El nombre del cargo es obligatorio");
        if (c.nombre().length() > 60)
            throw new ValidacionException("El nombre del cargo no puede pasar de 60 caracteres");
        if (c.descripcion() != null && c.descripcion().length() > 200)
            throw new ValidacionException("La descripción no puede pasar de 200 caracteres");
    }
    }



