package com.seguros.api_gestion_polizas.config;

import com.seguros.api_gestion_polizas.model.Poliza;
import com.seguros.api_gestion_polizas.model.Riesgo;
import com.seguros.api_gestion_polizas.repository.PolizaRepository;
import com.seguros.api_gestion_polizas.repository.RiesgoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner{

    @Autowired
    private PolizaRepository polizaRepository;
    
    @Autowired
    private RiesgoRepository riesgoRepository;
    
    @Override
    public void run(String... args) {
        // Póliza Individual
        Poliza poliza1 = new Poliza();
        poliza1.setTipo(Poliza.TipoPoliza.INDIVIDUAL);
        poliza1.setEstado(Poliza.EstadoPoliza.ACTIVA);
        poliza1.setCanon(1000.0);
        poliza1.setPrima(500.0);
        poliza1.setDescripcion("Seguro de vida individual");
        
        Riesgo riesgo1 = new Riesgo();
        riesgo1.setNombre("Muerte accidental");
        riesgo1.setDescripcion("Cobertura por muerte accidental");
        riesgo1.setMontoAsegurado(100000.0);
        riesgo1.setPoliza(poliza1);
        
        poliza1.getRiesgos().add(riesgo1);
        
        // Póliza Colectiva
        Poliza poliza2 = new Poliza();
        poliza2.setTipo(Poliza.TipoPoliza.COLECTIVA);
        poliza2.setEstado(Poliza.EstadoPoliza.ACTIVA);
        poliza2.setCanon(5000.0);
        poliza2.setPrima(2500.0);
        poliza2.setDescripcion("Seguro de salud colectivo");
        
        polizaRepository.save(poliza1);
        polizaRepository.save(poliza2);
        riesgoRepository.save(riesgo1);
    }

}
