package com.sistema.academico.modelo;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "inscripciones")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Inscripcion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "estudiante_id", nullable = false)
    private Estudiante estudiante;

    @ManyToOne
    @JoinColumn(name = "materia_id", nullable = false)
    private Materia materia;

    @Column(name = "fecha_inscripcion", nullable = false)
    private LocalDateTime fechaInscripcion;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoInscripcion estado = EstadoInscripcion.ACTIVA;

    @OneToMany(mappedBy = "inscripcion", cascade = CascadeType.ALL)
    private List<Calificacion> calificaciones;

    @PrePersist
    protected void alCrear() {
        fechaInscripcion = LocalDateTime.now();
    }

    public enum EstadoInscripcion {
        ACTIVA, RETIRADA, COMPLETADA
    }
}