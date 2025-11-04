package com.sistema.academico.repositorio;

import com.sistema.academico.modelo.Materia;
import com.sistema.academico.modelo.Periodo;
import com.sistema.academico.modelo.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface MateriaRepositorio extends JpaRepository<Materia, Long> {
    Optional<Materia> findByCodigo(String codigo);
    Boolean existsByCodigo(String codigo);
    List<Materia> findByActivaTrue();
    List<Materia> findByPeriodo(Periodo periodo);
    List<Materia> findByProfesor(Usuario profesor);
    List<Materia> findByPeriodoAndActivaTrue(Periodo periodo);
}