package com.atletismo.api_atletismo.service;

import com.atletismo.api_atletismo.model.Sede;
import com.atletismo.api_atletismo.repository.SedeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SedeService {

    private final SedeRepository sedeRepository;

    public List<Sede> listarTodas() {
        return sedeRepository.findAll();
    }

    public Sede buscarPorId(Long id) {
        return sedeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sede no encontrada con ID: " + id));
    }

    public Sede crear(Sede sede) {
        return sedeRepository.save(sede);
    }

    public Sede actualizar(Long id, Sede datos) {
        Sede existente = buscarPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setDireccion(datos.getDireccion());
        existente.setCiudad(datos.getCiudad());
        existente.setTelefono(datos.getTelefono());
        return sedeRepository.save(existente);
    }

    public void eliminar(Long id) {
        Sede existente = buscarPorId(id);
        sedeRepository.delete(existente);
    }
}