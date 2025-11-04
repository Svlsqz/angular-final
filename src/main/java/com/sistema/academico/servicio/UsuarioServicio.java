package com.sistema.academico.servicio;

import com.sistema.academico.modelo.Usuario;
import com.sistema.academico.repositorio.UsuarioRepositorio;
import com.sistema.academico.excepcion.RecursoNoEncontradoExcepcion;
import com.sistema.academico.excepcion.RecursoDuplicadoExcepcion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class UsuarioServicio {

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<Usuario> obtenerTodos() {
        return usuarioRepositorio.findAll();
    }

    public List<Usuario> obtenerActivos() {
        return usuarioRepositorio.findByActivoTrue();
    }

    public List<Usuario> obtenerProfesores() {
        return usuarioRepositorio.findByRol(Usuario.RolUsuario.PROFESOR);
    }

    public Usuario obtenerPorId(Long id) {
        return usuarioRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Usuario no encontrado con id: " + id));
    }

    public Usuario crear(Usuario usuario) {
        if (usuarioRepositorio.existsByEmail(usuario.getEmail())) {
            throw new RecursoDuplicadoExcepcion("El email ya está registrado: " + usuario.getEmail());
        }

        usuario.setContrasena(passwordEncoder.encode(usuario.getContrasena()));
        return usuarioRepositorio.save(usuario);
    }

    public Usuario actualizar(Long id, Usuario usuarioActualizado) {
        Usuario usuario = obtenerPorId(id);

        if (!usuario.getEmail().equals(usuarioActualizado.getEmail()) &&
                usuarioRepositorio.existsByEmail(usuarioActualizado.getEmail())) {
            throw new RecursoDuplicadoExcepcion("El email ya está registrado: " + usuarioActualizado.getEmail());
        }

        usuario.setNombre(usuarioActualizado.getNombre());
        usuario.setEmail(usuarioActualizado.getEmail());
        usuario.setRol(usuarioActualizado.getRol());
        usuario.setActivo(usuarioActualizado.getActivo());

        if (usuarioActualizado.getContrasena() != null && !usuarioActualizado.getContrasena().isEmpty()) {
            usuario.setContrasena(passwordEncoder.encode(usuarioActualizado.getContrasena()));
        }

        return usuarioRepositorio.save(usuario);
    }

    public void eliminar(Long id) {
        Usuario usuario = obtenerPorId(id);
        usuario.setActivo(false);
        usuarioRepositorio.save(usuario);
    }

    public void cambiarEstado(Long id, Boolean activo) {
        Usuario usuario = obtenerPorId(id);
        usuario.setActivo(activo);
        usuarioRepositorio.save(usuario);
    }
}