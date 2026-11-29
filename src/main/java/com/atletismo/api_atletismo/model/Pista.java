package com.atletismo.api_atletismo.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Entity
@Table(name = "pistas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pista {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre de la pista es obligatorio")
    @Column(nullable = false, length = 80)
    private String nombre;

    @NotBlank(message = "El tipo de superficie es obligatorio")
    @Column(name = "tipo_superficie", nullable = false, length = 50)
    private String tipoSuperficie;

    @NotNull(message = "La longitud en metros es obligatoria")
    @Positive(message = "La longitud debe ser mayor a cero")
    @Column(name = "longitud_metros", nullable = false)
    private Double longitudMetros;

    @NotNull(message = "La cantidad de andariveles es obligatoria")
    @Positive(message = "La cantidad de andariveles debe ser positiva")
    @Column(nullable = false)
    private Integer andariveles;

    @NotNull(message = "La sede es obligatoria")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "sede_id", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Sede sede;
}