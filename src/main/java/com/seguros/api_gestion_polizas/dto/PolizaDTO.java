package com.seguros.api_gestion_polizas.dto;

import lombok.Data;
import com.seguros.api_gestion_polizas.model.Poliza;

@Data
public class PolizaDTO {

    private Long id;
    private String tipo;
    private String estado;
    private Double canon;
    private Double prima;
    private String descripcion;
    private Integer cantidadRiesgos;
    
    public static PolizaDTO fromEntity(Poliza poliza) {
        PolizaDTO dto = new PolizaDTO();
        dto.setId(poliza.getId());
        dto.setTipo(poliza.getTipo().name());
        dto.setEstado(poliza.getEstado().name());
        dto.setCanon(poliza.getCanon());
        dto.setPrima(poliza.getPrima());
        dto.setDescripcion(poliza.getDescripcion());
        dto.setCantidadRiesgos(poliza.getRiesgos().size());
        return dto;
    }
    
}
