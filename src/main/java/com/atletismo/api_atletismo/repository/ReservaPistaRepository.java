package com.atletismo.api_atletismo.repository;

import com.atletismo.api_atletismo.model.ReservaPista;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface ReservaPistaRepository extends JpaRepository<ReservaPista, Long> {

    List<ReservaPista> findByPistaIdAndFecha(Long pistaId, LocalDate fecha);

    @Query("""
           SELECT COUNT(r) > 0 FROM ReservaPista r
           WHERE r.pista.id = :pistaId
             AND r.fecha = :fecha
             AND r.estado <> 'CANCELADA'
             AND (:idExcluir IS NULL OR r.id <> :idExcluir)
             AND r.horaInicio < :horaFin
             AND r.horaFin > :horaInicio
           """)
    boolean existeSolapamiento(
            @Param("pistaId") Long pistaId,
            @Param("fecha") LocalDate fecha,
            @Param("horaInicio") LocalTime horaInicio,
            @Param("horaFin") LocalTime horaFin,
            @Param("idExcluir") Long idExcluir
    );
}