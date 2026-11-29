package com.atletismo.api_atletismo.service;

import com.atletismo.api_atletismo.model.Sede;
import com.atletismo.api_atletismo.model.Torneo;
import com.atletismo.api_atletismo.repository.TorneoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TorneoService {

    private final TorneoRepository torneoRepository;
    private final SedeService sedeService;

    public List<Torneo> listarTodos() {
        return torneoRepository.findAll();
    }

    public Torneo buscarPorId(Long id) {
        return torneoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Torneo no encontrado con ID: " + id));
    }

    public Torneo crear(Torneo torneo) {
        validarFechas(torneo);
        Sede sede = sedeService.buscarPorId(torneo.getSede().getId());
        torneo.setSede(sede);
        return torneoRepository.save(torneo);
    }

    public Torneo actualizar(Long id, Torneo datos) {
        validarFechas(datos);
        Torneo existente = buscarPorId(id);
        Sede sede = sedeService.buscarPorId(datos.getSede().getId());
        existente.setNombre(datos.getNombre());
        existente.setFechaInicio(datos.getFechaInicio());
        existente.setFechaFin(datos.getFechaFin());
        existente.setEstado(datos.getEstado());
        existente.setSede(sede);
        return torneoRepository.save(existente);
    }

    public void eliminar(Long id) {
        Torneo existente = buscarPorId(id);
        torneoRepository.delete(existente);
    }

    private void validarFechas(Torneo torneo) {
        if (torneo.getFechaFin().isBefore(torneo.getFechaInicio())) {
            throw new RuntimeException("La fecha de fin del torneo no puede ser anterior a la fecha de inicio");
        }
    }
}