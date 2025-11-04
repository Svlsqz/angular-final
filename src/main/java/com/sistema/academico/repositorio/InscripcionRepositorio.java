package com.sistema.academico.repositorio;

import com.sistema.academico.modelo.Inscripcion;
import com.sistema.academico.modelo.Estudiante;
import com.sistema.academico.modelo.Materia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface InscripcionRepositorio extends JpaRepository<Inscripcion, Long> {
    List<Inscripcion> findByEstudiante(Estudiante estudiante);
    List<Inscripcion> findByMateria(Materia materia);
    Optional<Inscripcion> findByEstudianteAndMateria(Estudiante estudiante, Materia materia);
    Boolean existsByEstudianteAndMateria(Estudiante estudiante, Materia materia);

    @Query("SELECT i FROM Inscripcion i WHERE i.estudiante.id = :estudianteId AND i.estado = 'ACTIVA'")
    List<Inscripcion> findInscripcionesActivasPorEstudiante(@Param("estudianteId") Long estudianteId);

    @Query("SELECT i FROM Inscripcion i WHERE i.materia.id = :materiaId AND i.estado = 'ACTIVA'")
    List<Inscripcion> findInscripcionesActivasPorMateria(@Param("materiaId") Long materiaId);
}