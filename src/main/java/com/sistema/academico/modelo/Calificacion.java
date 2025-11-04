package com.sistema.academico.modelo;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "calificaciones")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Calificacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "inscripcion_id", nullable = false)
    private Inscripcion inscripcion;

    @NotBlank(message = "El tipo de evaluación es obligatorio")
    @Column(nullable = false)
    private String tipoEvaluacion; // Parcial 1, 2, Final, etc.

    @NotNull(message = "La nota es obligatoria")
    @DecimalMin(value = "0.0", message = "La nota mínima es 0")
    @DecimalMax(value = "100.0", message = "La nota máxima es 100")
    @Column(nullable = false)
    private Double nota;

    @Min(value = 1, message = "El porcentaje mínimo es 1")
    @Max(value = 100, message = "El porcentaje máximo es 100")
    @Column(nullable = false)
    private Integer porcentaje;

    @Column(name = "fecha_registro")
    private LocalDateTime fechaRegistro;

    @Column(length = 500)
    private String observaciones;

    @PrePersist
    protected void alCrear() {
        fechaRegistro = LocalDateTime.now();
    }
}