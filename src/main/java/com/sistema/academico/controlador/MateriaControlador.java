package com.sistema.academico.controlador;

import com.sistema.academico.modelo.Materia;
import com.sistema.academico.servicio.MateriaServicio;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/materias")
@CrossOrigin(origins = "*")
public class MateriaControlador {

    @Autowired
    private MateriaServicio materiaServicio;

    @GetMapping
    public ResponseEntity<List<Materia>> obtenerTodas() {
        return ResponseEntity.ok(materiaServicio.obtenerTodas());
    }

    @GetMapping("/activas")
    public ResponseEntity<List<Materia>> obtenerActivas() {
        return ResponseEntity.ok(materiaServicio.obtenerActivas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Materia> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(materiaServicio.obtenerPorId(id));
    }

    @GetMapping("/periodo/{periodoId}")
    public ResponseEntity<List<Materia>> obtenerPorPeriodo(@PathVariable Long periodoId) {
        return ResponseEntity.ok(materiaServicio.obtenerPorPeriodo(periodoId));
    }

    @GetMapping("/profesor/{profesorId}")
    public ResponseEntity<List<Materia>> obtenerPorProfesor(@PathVariable Long profesorId) {
        return ResponseEntity.ok(materiaServicio.obtenerPorProfesor(profesorId));
    }

    @PostMapping
    public ResponseEntity<Materia> crear(@Valid @RequestBody Materia materia) {
        return ResponseEntity.status(HttpStatus.CREATED).body(materiaServicio.crear(materia));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Materia> actualizar(@PathVariable Long id, @Valid @RequestBody Materia materia) {
        return ResponseEntity.ok(materiaServicio.actualizar(id, materia));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        materiaServicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}