package com.utl.parque_atracciones.Services;

import com.utl.parque_atracciones.DTOs.AjusteStockDTO;
import com.utl.parque_atracciones.DTOs.LocalProductoDTO;
import com.utl.parque_atracciones.Exceptions.RecursoNoEncontradoException;
import com.utl.parque_atracciones.Exceptions.ValidacionException;
import com.utl.parque_atracciones.Models.LocalProducto;
import com.utl.parque_atracciones.Repositories.LocalProductoRepository;
import com.utl.parque_atracciones.Repositories.LocalRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LocalProductoService {

    private final LocalProductoRepository repo;
    private final LocalRepository localRepo;

    public LocalProductoService(LocalProductoRepository repo, LocalRepository localRepo) {
        this.repo = repo;
        this.localRepo = localRepo;
    }

    public LocalProductoDTO crear(int idLocal, LocalProductoDTO dto) {
        validarLocal(idLocal);
        if (dto.idProducto() == null) {
            throw new ValidacionException("El producto es obligatorio");
        }
        // el SP valida producto activo, precio, stock y que no esté ya en el local
        repo.crear(new LocalProducto(idLocal, null, dto.idProducto(), null, dto.precio(), dto.stock()));
        return obtener(idLocal, dto.idProducto());
    }

    public List<LocalProductoDTO> listar(int idLocal) {
        validarLocal(idLocal);
        return repo.listarPorLocal(idLocal).stream().map(this::aDTO).toList();
    }

    public LocalProductoDTO obtener(int idLocal, int idProducto) {
        return repo.buscarPorId(idLocal, idProducto).map(this::aDTO).orElseThrow(() ->
                new RecursoNoEncontradoException(
                        "El producto " + idProducto + " no está activo en el local " + idLocal));
    }

    public LocalProductoDTO actualizar(int idLocal, int idProducto, LocalProductoDTO dto) {
        obtener(idLocal, idProducto);
        repo.actualizarPrecio(idLocal, idProducto, dto.precio());    // el SP exige el precio
        return obtener(idLocal, idProducto);
    }

    public LocalProductoDTO ajustarStock(int idLocal, int idProducto, AjusteStockDTO dto) {
        obtener(idLocal, idProducto);
        repo.ajustarStock(idLocal, idProducto, dto.cantidad());      // el SP evita stock negativo
        return obtener(idLocal, idProducto);
    }

    public void eliminar(int idLocal, int idProducto) {
        obtener(idLocal, idProducto);
        repo.eliminar(idLocal, idProducto);
    }

    public LocalProductoDTO reactivar(int idLocal, int idProducto) {
        repo.reactivar(idLocal, idProducto);                          // el SP valida local y producto activos
        return obtener(idLocal, idProducto);
    }

    private void validarLocal(int idLocal) {
        localRepo.buscarPorId(idLocal).orElseThrow(() ->
                new RecursoNoEncontradoException("No existe el local con id " + idLocal));
    }

    private LocalProductoDTO aDTO(LocalProducto lp) {
        return new LocalProductoDTO(lp.idLocal(), lp.local(), lp.idProducto(), lp.producto(),
                lp.precio(), lp.stock());
    }
}
