package com.seguros.api_gestion_polizas.controller;

import com.seguros.api_gestion_polizas.service.CoreMockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/core-mock")
public class CoreMockController {

    @Autowired
    private CoreMockService coreMockService;
    
    @PostMapping("/evento")
    public ResponseEntity<Void> recibirEvento(@RequestBody Map<String, Object> evento) {
        String tipoEvento = (String) evento.get("evento");
        Integer polizaId = (Integer) evento.get("polizaId");
        
        coreMockService.enviarEventoCore(tipoEvento, polizaId.longValue());
        return ResponseEntity.ok().build();
    }

}
