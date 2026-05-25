package com.seguros.api_gestion_polizas.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Poliza {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Enumerated(EnumType.STRING)
    private TipoPoliza tipo;
    
    @Enumerated(EnumType.STRING)
    private EstadoPoliza estado;
    
    private Double canon;
    private Double prima;
    private String descripcion;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;
    
    @OneToMany(mappedBy = "poliza", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Riesgo> riesgos = new ArrayList<>();
    
    public enum TipoPoliza {
        INDIVIDUAL, COLECTIVA
    }
    
    public enum EstadoPoliza {
        ACTIVA, RENOVADA, CANCELADA
    }
    
    @PrePersist
    protected void onCreate() {
        fechaCreacion = LocalDateTime.now();
        fechaActualizacion = LocalDateTime.now();
        if (estado == null) estado = EstadoPoliza.ACTIVA;
    }
    
    @PreUpdate
    protected void onUpdate() {
        fechaActualizacion = LocalDateTime.now();
    }
    
}
