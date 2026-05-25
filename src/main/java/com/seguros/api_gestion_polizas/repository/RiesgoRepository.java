package com.seguros.api_gestion_polizas.repository;

import com.seguros.api_gestion_polizas.model.Riesgo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RiesgoRepository extends JpaRepository<Riesgo, Long> {

}
