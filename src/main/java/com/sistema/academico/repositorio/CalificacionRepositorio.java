package com.sistema.academico.repositorio;

import com.sistema.academico.modelo.Calificacion;
import com.sistema.academico.modelo.Inscripcion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CalificacionRepositorio extends JpaRepository<Calificacion, Long> {
    List<Calificacion> findByInscripcion(Inscripcion inscripcion);

    @Query("SELECT c FROM Calificacion c WHERE c.inscripcion.estudiante.id = :estudianteId")
    List<Calificacion> findByEstudianteId(@Param("estudianteId") Long estudianteId);

    @Query("SELECT c FROM Calificacion c WHERE c.inscripcion.materia.id = :materiaId")
    List<Calificacion> findByMateriaId(@Param("materiaId") Long materiaId);
}