package com.atletismo.api_atletismo.repository;

import com.atletismo.api_atletismo.model.Entrenador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EntrenadorRepository extends JpaRepository<Entrenador, Long> {
    boolean existsByDni(String dni);
}