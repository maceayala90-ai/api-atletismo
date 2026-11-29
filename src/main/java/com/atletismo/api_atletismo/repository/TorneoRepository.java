package com.atletismo.api_atletismo.repository;

import com.atletismo.api_atletismo.model.Torneo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TorneoRepository extends JpaRepository<Torneo, Long> {
    List<Torneo> findBySedeId(Long sedeId);
}