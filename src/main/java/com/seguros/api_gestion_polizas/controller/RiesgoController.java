package com.seguros.api_gestion_polizas.controller;

import com.seguros.api_gestion_polizas.service.PolizaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/riesgos")
public class RiesgoController {

    @Autowired
    private PolizaService polizaService;
    
    @PostMapping("/{id}/cancelar")
    public ResponseEntity<Void> cancelarRiesgo(@PathVariable Long id) {
        polizaService.cancelarRiesgo(id);
        return ResponseEntity.ok().build();
    }

}
