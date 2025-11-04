package com.sistema.academico.repositorio;

import com.sistema.academico.modelo.Periodo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface PeriodoRepositorio extends JpaRepository<Periodo, Long> {
    List<Periodo> findByActivoTrue();
    Optional<Periodo> findByNombre(String nombre);
    Boolean existsByNombre(String nombre);
}