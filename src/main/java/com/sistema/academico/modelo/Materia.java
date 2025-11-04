package com.sistema.academico.modelo;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "materias")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Materia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El código es obligatorio")
    @Column(unique = true, nullable = false, length = 20)
    private String codigo;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 3, max = 100)
    @Column(nullable = false)
    private String nombre;

    @Column(length = 500)
    private String descripcion;

    @NotNull(message = "Los créditos son obligatorios")
    @Min(value = 1, message = "Debe tener al menos 1 crédito")
    @Max(value = 10, message = "Máximo 10 créditos")
    private Integer creditos;

    @ManyToOne
    @JoinColumn(name = "periodo_id", nullable = false)
    @NotNull(message = "El periodo es obligatorio")
    private Periodo periodo;

    @ManyToOne
    @JoinColumn(name = "profesor_id", nullable = false)
    @NotNull(message = "El profesor es obligatorio")
    private Usuario profesor;

    @Column(nullable = false)
    private Boolean activa = true;

    @OneToMany(mappedBy = "materia", cascade = CascadeType.ALL)
    private List<Inscripcion> inscripciones;
}