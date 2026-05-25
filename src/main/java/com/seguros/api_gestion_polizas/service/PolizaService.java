package com.seguros.api_gestion_polizas.service;

import com.seguros.api_gestion_polizas.dto.PolizaDTO;
import com.seguros.api_gestion_polizas.dto.RiesgoDTO;
import com.seguros.api_gestion_polizas.model.Poliza;
import com.seguros.api_gestion_polizas.model.Riesgo;
import com.seguros.api_gestion_polizas.repository.PolizaRepository;
import com.seguros.api_gestion_polizas.repository.RiesgoRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class PolizaService {

    @Autowired
    private PolizaRepository polizaRepository;
    
    @Autowired
    private RiesgoRepository riesgoRepository;
    
    private static final double IPC = 0.05; // 5% de IPC para el ejemplo
    
    public List<PolizaDTO> listarPolizasPorTipoYEstado(String tipo, String estado) {
        Poliza.TipoPoliza tipoPoliza = Poliza.TipoPoliza.valueOf(tipo.toUpperCase());
        Poliza.EstadoPoliza estadoPoliza = Poliza.EstadoPoliza.valueOf(estado.toUpperCase());
        
        return polizaRepository.findByTipoAndEstado(tipoPoliza, estadoPoliza)
                .stream()
                .map(PolizaDTO::fromEntity)
                .collect(Collectors.toList());
    }
    
    public List<RiesgoDTO> listarRiesgosPorPoliza(Long polizaId) {
        Poliza poliza = polizaRepository.findById(polizaId)
                .orElseThrow(() -> new RuntimeException("Póliza no encontrada"));
        
        return poliza.getRiesgos().stream()
                .map(RiesgoDTO::fromEntity)
                .collect(Collectors.toList());
    }
    
    @Transactional
    public void renovarPoliza(Long polizaId) {
        Poliza poliza = polizaRepository.findById(polizaId)
                .orElseThrow(() -> new RuntimeException("Póliza no encontrada"));
        
        if (poliza.getEstado() == Poliza.EstadoPoliza.CANCELADA) {
            throw new RuntimeException("No se puede renovar una póliza cancelada");
        }
        
        // Incrementar canon y prima con IPC
        poliza.setCanon(poliza.getCanon() * (1 + IPC));
        poliza.setPrima(poliza.getPrima() * (1 + IPC));
        poliza.setEstado(Poliza.EstadoPoliza.RENOVADA);
        
        polizaRepository.save(poliza);
        log.info("Póliza {} renovada exitosamente", polizaId);
    }
    
    @Transactional
    public void cancelarPoliza(Long polizaId) {
        Poliza poliza = polizaRepository.findById(polizaId)
                .orElseThrow(() -> new RuntimeException("Póliza no encontrada"));
        
        poliza.setEstado(Poliza.EstadoPoliza.CANCELADA);
        
        // Cancelar todos los riesgos asociados
        poliza.getRiesgos().forEach(riesgo -> {
            riesgo.setEstado(Riesgo.EstadoRiesgo.CANCELADO);
            riesgoRepository.save(riesgo);
        });
        
        polizaRepository.save(poliza);
        log.info("Póliza {} cancelada junto con sus {} riesgos", polizaId, poliza.getRiesgos().size());
    }
    
    @Transactional
    public void agregarRiesgo(Long polizaId, String nombre, String descripcion, Double montoAsegurado) {
        Poliza poliza = polizaRepository.findById(polizaId)
                .orElseThrow(() -> new RuntimeException("Póliza no encontrada"));
        
        // Validar tipo de póliza
        if (poliza.getTipo() != Poliza.TipoPoliza.COLECTIVA) {
            throw new RuntimeException("Solo las pólizas colectivas pueden tener riesgos adicionales");
        }
        
        // Validar que la póliza no esté cancelada
        if (poliza.getEstado() == Poliza.EstadoPoliza.CANCELADA) {
            throw new RuntimeException("No se pueden agregar riesgos a una póliza cancelada");
        }
        
        Riesgo riesgo = new Riesgo();
        riesgo.setNombre(nombre);
        riesgo.setDescripcion(descripcion);
        riesgo.setMontoAsegurado(montoAsegurado);
        riesgo.setPoliza(poliza);
        
        poliza.getRiesgos().add(riesgo);
        riesgoRepository.save(riesgo);
        
        log.info("Riesgo {} agregado a la póliza {}", nombre, polizaId);
    }
    
    @Transactional
    public void cancelarRiesgo(Long riesgoId) {
        Riesgo riesgo = riesgoRepository.findById(riesgoId)
                .orElseThrow(() -> new RuntimeException("Riesgo no encontrado"));
        
        riesgo.setEstado(Riesgo.EstadoRiesgo.CANCELADO);
        riesgoRepository.save(riesgo);
        
        log.info("Riesgo {} cancelado", riesgoId);
    }

}
