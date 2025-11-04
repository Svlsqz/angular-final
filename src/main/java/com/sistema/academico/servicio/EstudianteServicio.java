package com.sistema.academico.servicio;

import com.sistema.academico.modelo.Estudiante;
import com.sistema.academico.repositorio.EstudianteRepositorio;
import com.sistema.academico.excepcion.RecursoNoEncontradoExcepcion;
import com.sistema.academico.excepcion.RecursoDuplicadoExcepcion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class EstudianteServicio {

    @Autowired
    private EstudianteRepositorio estudianteRepositorio;

    public List<Estudiante> obtenerTodos() {
        return estudianteRepositorio.findAll();
    }

    public List<Estudiante> obtenerActivos() {
        return estudianteRepositorio.findByActivoTrue();
    }

    public Estudiante obtenerPorId(Long id) {
        return estudianteRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Estudiante no encontrado con id: " + id));
    }

    public Estudiante obtenerPorCodigo(String codigo) {
        return estudianteRepositorio.findByCodigo(codigo)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Estudiante no encontrado con código: " + codigo));
    }

    public List<Estudiante> buscarPorNombre(String nombre) {
        return estudianteRepositorio.findByNombreCompletoContainingIgnoreCase(nombre);
    }

    public Estudiante crear(Estudiante estudiante) {
        if (estudianteRepositorio.existsByCodigo(estudiante.getCodigo())) {
            throw new RecursoDuplicadoExcepcion("El código ya está registrado: " + estudiante.getCodigo());
        }

        if (estudianteRepositorio.existsByEmail(estudiante.getEmail())) {
            throw new RecursoDuplicadoExcepcion("El email ya está registrado: " + estudiante.getEmail());
        }

        return estudianteRepositorio.save(estudiante);
    }

    public Estudiante actualizar(Long id, Estudiante estudianteActualizado) {
        Estudiante estudiante = obtenerPorId(id);

        if (!estudiante.getCodigo().equals(estudianteActualizado.getCodigo()) &&
                estudianteRepositorio.existsByCodigo(estudianteActualizado.getCodigo())) {
            throw new RecursoDuplicadoExcepcion("El código ya está registrado: " + estudianteActualizado.getCodigo());
        }

        if (!estudiante.getEmail().equals(estudianteActualizado.getEmail()) &&
                estudianteRepositorio.existsByEmail(estudianteActualizado.getEmail())) {
            throw new RecursoDuplicadoExcepcion("El email ya está registrado: " + estudianteActualizado.getEmail());
        }

        estudiante.setCodigo(estudianteActualizado.getCodigo());
        estudiante.setNombreCompleto(estudianteActualizado.getNombreCompleto());
        estudiante.setEmail(estudianteActualizado.getEmail());
        estudiante.setTelefono(estudianteActualizado.getTelefono());
        estudiante.setFechaNacimiento(estudianteActualizado.getFechaNacimiento());
        estudiante.setDireccion(estudianteActualizado.getDireccion());
        estudiante.setActivo(estudianteActualizado.getActivo());

        return estudianteRepositorio.save(estudiante);
    }

    public void eliminar(Long id) {
        Estudiante estudiante = obtenerPorId(id);
        estudiante.setActivo(false);
        estudianteRepositorio.save(estudiante);
    }
}