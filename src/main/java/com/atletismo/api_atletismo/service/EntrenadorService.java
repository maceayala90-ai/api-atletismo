package com.atletismo.api_atletismo.service;

import com.atletismo.api_atletismo.model.Entrenador;
import com.atletismo.api_atletismo.repository.EntrenadorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EntrenadorService {

    private final EntrenadorRepository entrenadorRepository;

    public List<Entrenador> listarTodos() {
        return entrenadorRepository.findAll();
    }

    public Entrenador buscarPorId(Long id) {
        return entrenadorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Entrenador no encontrado con ID: " + id));
    }

    public Entrenador crear(Entrenador entrenador) {
        if (entrenadorRepository.existsByDni(entrenador.getDni())) {
            throw new RuntimeException("Ya existe un entrenador registrado con el DNI: " + entrenador.getDni());
        }
        return entrenadorRepository.save(entrenador);
    }

    public Entrenador actualizar(Long id, Entrenador datos) {
        Entrenador existente = buscarPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setApellido(datos.getApellido());
        existente.setDni(datos.getDni());
        existente.setEmail(datos.getEmail());
        existente.setEspecialidad(datos.getEspecialidad());
        return entrenadorRepository.save(existente);
    }

    public void eliminar(Long id) {
        Entrenador existente = buscarPorId(id);
        entrenadorRepository.delete(existente);
    }
}