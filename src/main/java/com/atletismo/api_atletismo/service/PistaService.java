package com.atletismo.api_atletismo.service;

import com.atletismo.api_atletismo.model.Pista;
import com.atletismo.api_atletismo.model.Sede;
import com.atletismo.api_atletismo.repository.PistaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PistaService {

    private final PistaRepository pistaRepository;
    private final SedeService sedeService;

    public List<Pista> listarTodas() {
        return pistaRepository.findAll();
    }

    public Pista buscarPorId(Long id) {
        return pistaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pista no encontrada con ID: " + id));
    }

    public Pista crear(Pista pista) {
        Sede sede = sedeService.buscarPorId(pista.getSede().getId());
        pista.setSede(sede);
        return pistaRepository.save(pista);
    }

    public Pista actualizar(Long id, Pista datos) {
        Pista existente = buscarPorId(id);
        Sede sede = sedeService.buscarPorId(datos.getSede().getId());
        existente.setNombre(datos.getNombre());
        existente.setTipoSuperficie(datos.getTipoSuperficie());
        existente.setLongitudMetros(datos.getLongitudMetros());
        existente.setAndariveles(datos.getAndariveles());
        existente.setSede(sede);
        return pistaRepository.save(existente);
    }

    public void eliminar(Long id) {
        Pista existente = buscarPorId(id);
        pistaRepository.delete(existente);
    }
}