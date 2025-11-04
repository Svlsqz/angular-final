package com.sistema.academico.repositorio;

import com.sistema.academico.modelo.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

@Repository
public interface EstudianteRepositorio extends JpaRepository<Estudiante, Long> {
    Optional<Estudiante> findByCodigo(String codigo);
    Boolean existsByCodigo(String codigo);
    Boolean existsByEmail(String email);
    List<Estudiante> findByActivoTrue();
    List<Estudiante> findByNombreCompletoContainingIgnoreCase(String nombre);
}