package com.sistema.academico.controlador;

import com.sistema.academico.dto.AutenticacionRespuestaDTO;
import com.sistema.academico.dto.LoginDTO;
import com.sistema.academico.modelo.Usuario;
import com.sistema.academico.servicio.AutenticacionServicio;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AutenticacionControlador {

    @Autowired
    private AutenticacionServicio autenticacionServicio;

    @PostMapping("/login")
    public ResponseEntity<AutenticacionRespuestaDTO> login(@Valid @RequestBody LoginDTO loginDTO) {
        AutenticacionRespuestaDTO respuesta = autenticacionServicio.login(loginDTO);
        return ResponseEntity.ok(respuesta);
    }

    @PostMapping("/registro")
    public ResponseEntity<Usuario> registro(@Valid @RequestBody Usuario usuario) {
        Usuario nuevoUsuario = autenticacionServicio.registrarUsuario(usuario);
        return ResponseEntity.ok(nuevoUsuario);
    }
}