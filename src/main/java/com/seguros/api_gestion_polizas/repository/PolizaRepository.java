package com.seguros.api_gestion_polizas.repository;

import com.seguros.api_gestion_polizas.model.Poliza;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PolizaRepository extends JpaRepository<Poliza, Long> {

    List<Poliza> findByTipoAndEstado(Poliza.TipoPoliza tipo, Poliza.EstadoPoliza estado);

}
