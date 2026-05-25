package com.seguros.api_gestion_polizas.dto;

import lombok.Data;
import com.seguros.api_gestion_polizas.model.Riesgo;

@Data
public class RiesgoDTO {

    private Long id;
    private String nombre;
    private String descripcion;
    private Double montoAsegurado;
    private String estado;
    
    public static RiesgoDTO fromEntity(Riesgo riesgo) {
        RiesgoDTO dto = new RiesgoDTO();
        dto.setId(riesgo.getId());
        dto.setNombre(riesgo.getNombre());
        dto.setDescripcion(riesgo.getDescripcion());
        dto.setMontoAsegurado(riesgo.getMontoAsegurado());
        dto.setEstado(riesgo.getEstado().name());
        return dto;
    }

}
