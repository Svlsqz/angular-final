package com.sistema.academico.servicio;

import com.sistema.academico.modelo.Materia;
import com.sistema.academico.modelo.Periodo;
import com.sistema.academico.modelo.Usuario;
import com.sistema.academico.repositorio.MateriaRepositorio;
import com.sistema.academico.excepcion.RecursoNoEncontradoExcepcion;
import com.sistema.academico.excepcion.RecursoDuplicadoExcepcion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class MateriaServicio {

    @Autowired
    private MateriaRepositorio materiaRepositorio;

    @Autowired
    private PeriodoServicio periodoServicio;

    @Autowired
    private UsuarioServicio usuarioServicio;

    public List<Materia> obtenerTodas() {
        return materiaRepositorio.findAll();
    }

    public List<Materia> obtenerActivas() {
        return materiaRepositorio.findByActivaTrue();
    }

    public Materia obtenerPorId(Long id) {
        return materiaRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Materia no encontrada con id: " + id));
    }

    public List<Materia> obtenerPorPeriodo(Long periodoId) {
        Periodo periodo = periodoServicio.obtenerPorId(periodoId);
        return materiaRepositorio.findByPeriodoAndActivaTrue(periodo);
    }

    public List<Materia> obtenerPorProfesor(Long profesorId) {
        Usuario profesor = usuarioServicio.obtenerPorId(profesorId);
        return materiaRepositorio.findByProfesor(profesor);
    }

    public Materia crear(Materia materia) {
        if (materiaRepositorio.existsByCodigo(materia.getCodigo())) {
            throw new RecursoDuplicadoExcepcion("El código de materia ya existe: " + materia.getCodigo());
        }

        // Validar que el periodo y profesor existan
        periodoServicio.obtenerPorId(materia.getPeriodo().getId());
        usuarioServicio.obtenerPorId(materia.getProfesor().getId());

        return materiaRepositorio.save(materia);
    }

    public Materia actualizar(Long id, Materia materiaActualizada) {
        Materia materia = obtenerPorId(id);

        if (!materia.getCodigo().equals(materiaActualizada.getCodigo()) &&
                materiaRepositorio.existsByCodigo(materiaActualizada.getCodigo())) {
            throw new RecursoDuplicadoExcepcion("El código de materia ya existe: " + materiaActualizada.getCodigo());
        }

        materia.setCodigo(materiaActualizada.getCodigo());
        materia.setNombre(materiaActualizada.getNombre());
        materia.setDescripcion(materiaActualizada.getDescripcion());
        materia.setCreditos(materiaActualizada.getCreditos());
        materia.setPeriodo(materiaActualizada.getPeriodo());
        materia.setProfesor(materiaActualizada.getProfesor());
        materia.setActiva(materiaActualizada.getActiva());

        return materiaRepositorio.save(materia);
    }

    public void eliminar(Long id) {
        Materia materia = obtenerPorId(id);
        materia.setActiva(false);
        materiaRepositorio.save(materia);
    }
}