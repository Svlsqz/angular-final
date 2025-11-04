package com.sistema.academico.servicio;

import com.sistema.academico.modelo.Inscripcion;
import com.sistema.academico.modelo.Estudiante;
import com.sistema.academico.modelo.Materia;
import com.sistema.academico.repositorio.InscripcionRepositorio;
import com.sistema.academico.excepcion.RecursoNoEncontradoExcepcion;
import com.sistema.academico.excepcion.RecursoDuplicadoExcepcion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class InscripcionServicio {

    @Autowired
    private InscripcionRepositorio inscripcionRepositorio;

    @Autowired
    private EstudianteServicio estudianteServicio;

    @Autowired
    private MateriaServicio materiaServicio;

    public List<Inscripcion> obtenerTodas() {
        return inscripcionRepositorio.findAll();
    }

    public Inscripcion obtenerPorId(Long id) {
        return inscripcionRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Inscripción no encontrada con id: " + id));
    }

    public List<Inscripcion> obtenerPorEstudiante(Long estudianteId) {
        Estudiante estudiante = estudianteServicio.obtenerPorId(estudianteId);
        return inscripcionRepositorio.findByEstudiante(estudiante);
    }

    public List<Inscripcion> obtenerPorMateria(Long materiaId) {
        Materia materia = materiaServicio.obtenerPorId(materiaId);
        return inscripcionRepositorio.findByMateria(materia);
    }

    public List<Inscripcion> obtenerInscripcionesActivas(Long estudianteId) {
        return inscripcionRepositorio.findInscripcionesActivasPorEstudiante(estudianteId);
    }

    public Inscripcion crear(Inscripcion inscripcion) {
        Estudiante estudiante = estudianteServicio.obtenerPorId(inscripcion.getEstudiante().getId());
        Materia materia = materiaServicio.obtenerPorId(inscripcion.getMateria().getId());

        if (inscripcionRepositorio.existsByEstudianteAndMateria(estudiante, materia)) {
            throw new RecursoDuplicadoExcepcion("El estudiante ya está inscrito en esta materia");
        }

        inscripcion.setEstudiante(estudiante);
        inscripcion.setMateria(materia);

        return inscripcionRepositorio.save(inscripcion);
    }

    public Inscripcion actualizar(Long id, Inscripcion inscripcionActualizada) {
        Inscripcion inscripcion = obtenerPorId(id);
        inscripcion.setEstado(inscripcionActualizada.getEstado());
        return inscripcionRepositorio.save(inscripcion);
    }

    public void eliminar(Long id) {
        Inscripcion inscripcion = obtenerPorId(id);
        inscripcion.setEstado(Inscripcion.EstadoInscripcion.RETIRADA);
        inscripcionRepositorio.save(inscripcion);
    }
}