package com.atletismo.api_atletismo.service;

import com.atletismo.api_atletismo.model.Atleta;
import com.atletismo.api_atletismo.model.Entrenador;
import com.atletismo.api_atletismo.repository.AtletaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AtletaService {

    private final AtletaRepository atletaRepository;
    private final EntrenadorService entrenadorService;

    public List<Atleta> listarTodos() {
        return atletaRepository.findAll();
    }

    public Atleta buscarPorId(Long id) {
        return atletaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Atleta no encontrado con ID: " + id));
    }

    public Atleta crear(Atleta atleta) {
        if (atletaRepository.existsByDni(atleta.getDni())) {
            throw new RuntimeException("Ya existe un atleta registrado con el DNI: " + atleta.getDni());
        }
        if (atleta.getEntrenador() != null && atleta.getEntrenador().getId() != null) {
            Entrenador entrenador = entrenadorService.buscarPorId(atleta.getEntrenador().getId());
            atleta.setEntrenador(entrenador);
        } else {
            atleta.setEntrenador(null);
        }
        return atletaRepository.save(atleta);
    }

    public Atleta actualizar(Long id, Atleta datos) {
        Atleta existente = buscarPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setApellido(datos.getApellido());
        existente.setDni(datos.getDni());
        existente.setFechaNacimiento(datos.getFechaNacimiento());
        existente.setGenero(datos.getGenero());
        existente.setNacionalidad(datos.getNacionalidad());
        if (datos.getEntrenador() != null && datos.getEntrenador().getId() != null) {
            existente.setEntrenador(entrenadorService.buscarPorId(datos.getEntrenador().getId()));
        } else {
            existente.setEntrenador(null);
        }
        return atletaRepository.save(existente);
    }

    public void eliminar(Long id) {
        Atleta existente = buscarPorId(id);
        atletaRepository.delete(existente);
    }
}