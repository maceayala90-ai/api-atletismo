package com.atletismo.api_atletismo.service;

import com.atletismo.api_atletismo.model.*;
import com.atletismo.api_atletismo.repository.InscripcionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InscripcionService {

    private final InscripcionRepository inscripcionRepository;
    private final TorneoService torneoService;
    private final AtletaService atletaService;
    private final DisciplinaService disciplinaService;

    public List<Inscripcion> listarTodas() {
        return inscripcionRepository.findAll();
    }

    public Inscripcion buscarPorId(Long id) {
        return inscripcionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Inscripción no encontrada con ID: " + id));
    }

    public Inscripcion crear(Inscripcion inscripcion) {
        Torneo torneo = torneoService.buscarPorId(inscripcion.getTorneo().getId());
        Atleta atleta = atletaService.buscarPorId(inscripcion.getAtleta().getId());
        Disciplina disciplina = disciplinaService.buscarPorId(inscripcion.getDisciplina().getId());

        if (inscripcionRepository.existsByTorneoIdAndAtletaIdAndDisciplinaId(
                torneo.getId(), atleta.getId(), disciplina.getId())) {
            throw new RuntimeException("El atleta ya está inscrito en esa disciplina para este torneo");
        }

        inscripcion.setTorneo(torneo);
        inscripcion.setAtleta(atleta);
        inscripcion.setDisciplina(disciplina);
        return inscripcionRepository.save(inscripcion);
    }

    public Inscripcion actualizar(Long id, Inscripcion datos) {
        Inscripcion existente = buscarPorId(id);
        existente.setFechaInscripcion(datos.getFechaInscripcion());
        existente.setDorsal(datos.getDorsal());
        existente.setMarcaRegistrada(datos.getMarcaRegistrada());
        existente.setPosicion(datos.getPosicion());
        existente.setTorneo(torneoService.buscarPorId(datos.getTorneo().getId()));
        existente.setAtleta(atletaService.buscarPorId(datos.getAtleta().getId()));
        existente.setDisciplina(disciplinaService.buscarPorId(datos.getDisciplina().getId()));
        return inscripcionRepository.save(existente);
    }

    public void eliminar(Long id) {
        Inscripcion existente = buscarPorId(id);
        inscripcionRepository.delete(existente);
    }
}