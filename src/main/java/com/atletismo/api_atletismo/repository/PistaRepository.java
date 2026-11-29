package com.atletismo.api_atletismo.repository;

import com.atletismo.api_atletismo.model.Pista;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PistaRepository extends JpaRepository<Pista, Long> {
    List<Pista> findBySedeId(Long sedeId);
}