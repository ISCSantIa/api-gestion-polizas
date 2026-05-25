package com.seguros.api_gestion_polizas.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class CoreMockService {

    public void enviarEventoCore(String evento, Long polizaId) {
        log.info("=== ENVÍO AL CORE MOCK ===");
        log.info("Evento: {}", evento);
        log.info("Póliza ID: {}", polizaId);
        log.info("Timestamp: {}", System.currentTimeMillis());
        log.info("Estado: SIMULADO EXITOSAMENTE");
        log.info("==========================");
    }

}
