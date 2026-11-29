package com.atletismo.api_atletismo.service;

import com.atletismo.api_atletismo.model.Disciplina;
import com.atletismo.api_atletismo.repository.DisciplinaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DisciplinaService {

    private final DisciplinaRepository disciplinaRepository;

    public List<Disciplina> listarTodas() {
        return disciplinaRepository.findAll();
    }

    public Disciplina buscarPorId(Long id) {
        return disciplinaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Disciplina no encontrada con ID: " + id));
    }

    public Disciplina crear(Disciplina disciplina) {
        if (disciplinaRepository.existsByNombreIgnoreCase(disciplina.getNombre())) {
            throw new RuntimeException("Ya existe una disciplina con ese nombre");
        }
        return disciplinaRepository.save(disciplina);
    }

    public Disciplina actualizar(Long id, Disciplina datos) {
        Disciplina existente = buscarPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setCategoria(datos.getCategoria());
        existente.setUnidadMedida(datos.getUnidadMedida());
        existente.setDescripcion(datos.getDescripcion());
        return disciplinaRepository.save(existente);
    }

    public void eliminar(Long id) {
        Disciplina existente = buscarPorId(id);
        disciplinaRepository.delete(existente);
    }
}