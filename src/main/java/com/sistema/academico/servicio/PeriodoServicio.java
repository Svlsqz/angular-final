package com.sistema.academico.servicio;

import com.sistema.academico.modelo.Periodo;
import com.sistema.academico.repositorio.PeriodoRepositorio;
import com.sistema.academico.excepcion.RecursoNoEncontradoExcepcion;
import com.sistema.academico.excepcion.RecursoDuplicadoExcepcion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class PeriodoServicio {

    @Autowired
    private PeriodoRepositorio periodoRepositorio;

    public List<Periodo> obtenerTodos() {
        return periodoRepositorio.findAll();
    }

    public List<Periodo> obtenerActivos() {
        return periodoRepositorio.findByActivoTrue();
    }

    public Periodo obtenerPorId(Long id) {
        return periodoRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Periodo no encontrado con id: " + id));
    }

    public Periodo crear(Periodo periodo) {
        if (periodoRepositorio.existsByNombre(periodo.getNombre())) {
            throw new RecursoDuplicadoExcepcion("El periodo ya existe: " + periodo.getNombre());
        }

        if (periodo.getFechaInicio().isAfter(periodo.getFechaFin())) {
            throw new IllegalArgumentException("La fecha de inicio no puede ser posterior a la fecha de fin");
        }

        return periodoRepositorio.save(periodo);
    }

    public Periodo actualizar(Long id, Periodo periodoActualizado) {
        Periodo periodo = obtenerPorId(id);

        if (!periodo.getNombre().equals(periodoActualizado.getNombre()) &&
                periodoRepositorio.existsByNombre(periodoActualizado.getNombre())) {
            throw new RecursoDuplicadoExcepcion("El periodo ya existe: " + periodoActualizado.getNombre());
        }

        if (periodoActualizado.getFechaInicio().isAfter(periodoActualizado.getFechaFin())) {
            throw new IllegalArgumentException("La fecha de inicio no puede ser posterior a la fecha de fin");
        }

        periodo.setNombre(periodoActualizado.getNombre());
        periodo.setFechaInicio(periodoActualizado.getFechaInicio());
        periodo.setFechaFin(periodoActualizado.getFechaFin());
        periodo.setActivo(periodoActualizado.getActivo());

        return periodoRepositorio.save(periodo);
    }

    public void eliminar(Long id) {
        Periodo periodo = obtenerPorId(id);
        periodo.setActivo(false);
        periodoRepositorio.save(periodo);
    }
}