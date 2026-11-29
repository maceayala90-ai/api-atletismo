package com.atletismo.api_atletismo.repository;

import com.atletismo.api_atletismo.model.Inscripcion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface InscripcionRepository extends JpaRepository<Inscripcion, Long> {
    List<Inscripcion> findByTorneoId(Long torneoId);
    List<Inscripcion> findByAtletaId(Long atletaId);
    boolean existsByTorneoIdAndAtletaIdAndDisciplinaId(Long torneoId, Long atletaId, Long disciplinaId);
}