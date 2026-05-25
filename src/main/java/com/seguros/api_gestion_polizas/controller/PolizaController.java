package com.seguros.api_gestion_polizas.controller;

import com.seguros.api_gestion_polizas.dto.CrearRiesgoRequest;
import com.seguros.api_gestion_polizas.dto.PolizaDTO;
import com.seguros.api_gestion_polizas.dto.RiesgoDTO;
import com.seguros.api_gestion_polizas.service.PolizaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/polizas")
public class PolizaController {

    @Autowired
    private PolizaService polizaService;
    
    @GetMapping
    public ResponseEntity<List<PolizaDTO>> listarPolizas(
            @RequestParam String tipo,
            @RequestParam String estado) {
        return ResponseEntity.ok(polizaService.listarPolizasPorTipoYEstado(tipo, estado));
    }
    
    @GetMapping("/{id}/riesgos")
    public ResponseEntity<List<RiesgoDTO>> listarRiesgos(@PathVariable Long id) {
        return ResponseEntity.ok(polizaService.listarRiesgosPorPoliza(id));
    }
    
    @PostMapping("/{id}/renovar")
    public ResponseEntity<Void> renovarPoliza(@PathVariable Long id) {
        polizaService.renovarPoliza(id);
        return ResponseEntity.ok().build();
    }
    
    @PostMapping("/{id}/cancelar")
    public ResponseEntity<Void> cancelarPoliza(@PathVariable Long id) {
        polizaService.cancelarPoliza(id);
        return ResponseEntity.ok().build();
    }
    
    @PostMapping("/{id}/riesgos")
    public ResponseEntity<Void> agregarRiesgo(
            @PathVariable Long id,
            @Valid @RequestBody CrearRiesgoRequest request) {
        polizaService.agregarRiesgo(id, request.getNombre(), 
                request.getDescripcion(), request.getMontoAsegurado());
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

}
