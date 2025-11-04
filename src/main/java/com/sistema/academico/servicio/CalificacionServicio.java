package com.sistema.academico.servicio;

import com.sistema.academico.modelo.Calificacion;
import com.sistema.academico.modelo.Inscripcion;
import com.sistema.academico.repositorio.CalificacionRepositorio;
import com.sistema.academico.excepcion.RecursoNoEncontradoExcepcion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional
public class CalificacionServicio {

    @Autowired
    private CalificacionRepositorio calificacionRepositorio;

    @Autowired
    private InscripcionServicio inscripcionServicio;

    public List<Calificacion> obtenerTodas() {
        return calificacionRepositorio.findAll();
    }

    public Calificacion obtenerPorId(Long id) {
        return calificacionRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Calificación no encontrada con id: " + id));
    }

    public List<Calificacion> obtenerPorInscripcion(Long inscripcionId) {
        Inscripcion inscripcion = inscripcionServicio.obtenerPorId(inscripcionId);
        return calificacionRepositorio.findByInscripcion(inscripcion);
    }

    public List<Calificacion> obtenerPorEstudiante(Long estudianteId) {
        return calificacionRepositorio.findByEstudianteId(estudianteId);
    }

    public List<Calificacion> obtenerPorMateria(Long materiaId) {
        return calificacionRepositorio.findByMateriaId(materiaId);
    }

    public Calificacion crear(Calificacion calificacion) {
        Inscripcion inscripcion = inscripcionServicio.obtenerPorId(calificacion.getInscripcion().getId());
        calificacion.setInscripcion(inscripcion);

        // Validar porcentajes
        validarPorcentajes(calificacion);

        return calificacionRepositorio.save(calificacion);
    }

    public Calificacion actualizar(Long id, Calificacion calificacionActualizada) {
        Calificacion calificacion = obtenerPorId(id);

        calificacion.setTipoEvaluacion(calificacionActualizada.getTipoEvaluacion());
        calificacion.setNota(calificacionActualizada.getNota());
        calificacion.setPorcentaje(calificacionActualizada.getPorcentaje());
        calificacion.setObservaciones(calificacionActualizada.getObservaciones());

        validarPorcentajes(calificacion);

        return calificacionRepositorio.save(calificacion);
    }

    public void eliminar(Long id) {
        Calificacion calificacion = obtenerPorId(id);
        calificacionRepositorio.delete(calificacion);
    }

    public Double calcularNotaFinal(Long inscripcionId) {
        List<Calificacion> calificaciones = obtenerPorInscripcion(inscripcionId);

        if (calificaciones.isEmpty()) {
            return 0.0;
        }

        double notaFinal = calificaciones.stream()
                .mapToDouble(c -> c.getNota() * c.getPorcentaje() / 100.0)
                .sum();

        return Math.round(notaFinal * 100.0) / 100.0;
    }

    private void validarPorcentajes(Calificacion nuevaCalificacion) {
        List<Calificacion> calificacionesExistentes =
                calificacionRepositorio.findByInscripcion(nuevaCalificacion.getInscripcion());

        int porcentajeTotal = calificacionesExistentes.stream()
                .filter(c -> !c.getId().equals(nuevaCalificacion.getId()))
                .mapToInt(Calificacion::getPorcentaje)
                .sum();

        porcentajeTotal += nuevaCalificacion.getPorcentaje();

        if (porcentajeTotal > 100) {
            throw new IllegalArgumentException(
                    "El porcentaje total excede el 100%. Total actual: " + porcentajeTotal + "%"
            );
        }
    }

    public Map<String, Object> obtenerEstadisticasMateria(Long materiaId) {
        List<Calificacion> calificaciones = obtenerPorMateria(materiaId);

        if (calificaciones.isEmpty()) {
            return Map.of(
                    "promedio", 0.0,
                    "notaMaxima", 0.0,
                    "notaMinima", 0.0,
                    "totalCalificaciones", 0
            );
        }

        double promedio = calificaciones.stream()
                .mapToDouble(Calificacion::getNota)
                .average()
                .orElse(0.0);

        double max = calificaciones.stream()
                .mapToDouble(Calificacion::getNota)
                .max()
                .orElse(0.0);

        double min = calificaciones.stream()
                .mapToDouble(Calificacion::getNota)
                .min()
                .orElse(0.0);

        return Map.of(
                "promedio", Math.round(promedio * 100.0) / 100.0,
                "notaMaxima", max,
                "notaMinima", min,
                "totalCalificaciones", calificaciones.size()
        );
    }
}