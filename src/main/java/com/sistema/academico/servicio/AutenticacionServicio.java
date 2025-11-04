package com.sistema.academico.servicio;

import com.sistema.academico.dto.AutenticacionRespuestaDTO;
import com.sistema.academico.dto.LoginDTO;
import com.sistema.academico.modelo.Usuario;
import com.sistema.academico.repositorio.UsuarioRepositorio;
import com.sistema.academico.seguridad.JwtUtilidad;
import com.sistema.academico.excepcion.RecursoNoEncontradoExcepcion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AutenticacionServicio {

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtilidad jwtUtilidad;

    @Autowired
    private AuthenticationManager authenticationManager;

    public AutenticacionRespuestaDTO login(LoginDTO loginDTO) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginDTO.getEmail(), loginDTO.getContrasena())
        );

        Usuario usuario = usuarioRepositorio.findByEmail(loginDTO.getEmail())
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("Usuario no encontrado"));

        String token = jwtUtilidad.generarToken(usuario.getEmail(), usuario.getRol().name());

        return new AutenticacionRespuestaDTO(
                token,
                "Bearer",
                usuario.getId(),
                usuario.getNombre(),
                usuario.getEmail(),
                usuario.getRol().name()
        );
    }

    public Usuario registrarUsuario(Usuario usuario) {
        if (usuarioRepositorio.existsByEmail(usuario.getEmail())) {
            throw new RecursoNoEncontradoExcepcion("El email ya está registrado");
        }

        usuario.setContrasena(passwordEncoder.encode(usuario.getContrasena()));
        return usuarioRepositorio.save(usuario);
    }
}