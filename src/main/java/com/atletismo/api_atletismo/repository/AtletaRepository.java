package com.atletismo.api_atletismo.repository;

import com.atletismo.api_atletismo.model.Atleta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AtletaRepository extends JpaRepository<Atleta, Long> {
    boolean existsByDni(String dni);
    List<Atleta> findByEntrenadorId(Long entrenadorId);
}