package com.atletismo.api_atletismo.service;

import com.atletismo.api_atletismo.model.*;
import com.atletismo.api_atletismo.repository.ReservaPistaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservaPistaService {

    private final ReservaPistaRepository reservaPistaRepository;
    private final PistaService pistaService;
    private final AtletaService atletaService;
    private final EntrenadorService entrenadorService;

    public List<ReservaPista> listarTodas() {
        return reservaPistaRepository.findAll();
    }

    public ReservaPista buscarPorId(Long id) {
        return reservaPistaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada con ID: " + id));
    }

    public ReservaPista crear(ReservaPista reserva) {
        validarHorarioYSolapamiento(reserva, null);
        asignarRelaciones(reserva);
        return reservaPistaRepository.save(reserva);
    }

    public ReservaPista actualizar(Long id, ReservaPista datos) {
        ReservaPista existente = buscarPorId(id);
        validarHorarioYSolapamiento(datos, id);
        existente.setFecha(datos.getFecha());
        existente.setHoraInicio(datos.getHoraInicio());
        existente.setHoraFin(datos.getHoraFin());
        existente.setMotivo(datos.getMotivo());
        existente.setEstado(datos.getEstado());
        existente.setPista(datos.getPista());
        existente.setAtleta(datos.getAtleta());
        existente.setEntrenador(datos.getEntrenador());
        asignarRelaciones(existente);
        return reservaPistaRepository.save(existente);
    }

    public void eliminar(Long id) {
        ReservaPista existente = buscarPorId(id);
        reservaPistaRepository.delete(existente);
    }

    private void validarHorarioYSolapamiento(ReservaPista reserva, Long idExcluir) {
        if (!reserva.getHoraFin().isAfter(reserva.getHoraInicio())) {
            throw new RuntimeException("La hora de fin debe ser posterior a la hora de inicio");
        }
        boolean solapada = reservaPistaRepository.existeSolapamiento(
                reserva.getPista().getId(),
                reserva.getFecha(),
                reserva.getHoraInicio(),
                reserva.getHoraFin(),
                idExcluir
        );
        if (solapada) {
            throw new RuntimeException("La pista ya se encuentra reservada en esa fecha y franja horaria");
        }
    }

    private void asignarRelaciones(ReservaPista reserva) {
        reserva.setPista(pistaService.buscarPorId(reserva.getPista().getId()));
        if (reserva.getAtleta() != null && reserva.getAtleta().getId() != null) {
            reserva.setAtleta(atletaService.buscarPorId(reserva.getAtleta().getId()));
        } else {
            reserva.setAtleta(null);
        }
        if (reserva.getEntrenador() != null && reserva.getEntrenador().getId() != null) {
            reserva.setEntrenador(entrenadorService.buscarPorId(reserva.getEntrenador().getId()));
        } else {
            reserva.setEntrenador(null);
        }
    }
}