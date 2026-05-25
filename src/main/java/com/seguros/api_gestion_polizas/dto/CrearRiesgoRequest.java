package com.seguros.api_gestion_polizas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CrearRiesgoRequest {

    @NotBlank(message = "El nombre es requerido")
    private String nombre;
    
    private String descripcion;
    
    @NotNull(message = "El monto asegurado es requerido")
    private Double montoAsegurado;

}
