package com.sistema.academico.controlador;

import com.sistema.academico.modelo.Estudiante;
import com.sistema.academico.servicio.EstudianteServicio;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
@CrossOrigin(origins = "*")
public class EstudianteControlador {

    @Autowired
    private EstudianteServicio estudianteServicio;

    @GetMapping
    public ResponseEntity<List<Estudiante>> obtenerTodos() {
        return ResponseEntity.ok(estudianteServicio.obtenerTodos());
    }

    @GetMapping("/activos")
    public ResponseEntity<List<Estudiante>> obtenerActivos() {
        return ResponseEntity.ok(estudianteServicio.obtenerActivos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Estudiante> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(estudianteServicio.obtenerPorId(id));
    }

    @GetMapping("/codigo/{codigo}")
    public ResponseEntity<Estudiante> obtenerPorCodigo(@PathVariable String codigo) {
        return ResponseEntity.ok(estudianteServicio.obtenerPorCodigo(codigo));
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Estudiante>> buscarPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(estudianteServicio.buscarPorNombre(nombre));
    }

    @PostMapping
    public ResponseEntity<Estudiante> crear(@Valid @RequestBody Estudiante estudiante) {
        return ResponseEntity.status(HttpStatus.CREATED).body(estudianteServicio.crear(estudiante));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Estudiante> actualizar(@PathVariable Long id, @Valid @RequestBody Estudiante estudiante) {
        return ResponseEntity.ok(estudianteServicio.actualizar(id, estudiante));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        estudianteServicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}