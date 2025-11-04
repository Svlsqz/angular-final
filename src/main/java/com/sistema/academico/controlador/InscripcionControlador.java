package com.sistema.academico.controlador;

import com.sistema.academico.modelo.Inscripcion;
import com.sistema.academico.servicio.InscripcionServicio;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/inscripciones")
@CrossOrigin(origins = "*")
public class InscripcionControlador {

    @Autowired
    private InscripcionServicio inscripcionServicio;

    @GetMapping
    public ResponseEntity<List<Inscripcion>> obtenerTodas() {
        return ResponseEntity.ok(inscripcionServicio.obtenerTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Inscripcion> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(inscripcionServicio.obtenerPorId(id));
    }

    @GetMapping("/estudiante/{estudianteId}")
    public ResponseEntity<List<Inscripcion>> obtenerPorEstudiante(@PathVariable Long estudianteId) {
        return ResponseEntity.ok(inscripcionServicio.obtenerPorEstudiante(estudianteId));
    }

    @GetMapping("/estudiante/{estudianteId}/activas")
    public ResponseEntity<List<Inscripcion>> obtenerInscripcionesActivas(@PathVariable Long estudianteId) {
        return ResponseEntity.ok(inscripcionServicio.obtenerInscripcionesActivas(estudianteId));
    }

    @GetMapping("/materia/{materiaId}")
    public ResponseEntity<List<Inscripcion>> obtenerPorMateria(@PathVariable Long materiaId) {
        return ResponseEntity.ok(inscripcionServicio.obtenerPorMateria(materiaId));
    }

    @PostMapping
    public ResponseEntity<Inscripcion> crear(@Valid @RequestBody Inscripcion inscripcion) {
        return ResponseEntity.status(HttpStatus.CREATED).body(inscripcionServicio.crear(inscripcion));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Inscripcion> actualizar(@PathVariable Long id, @Valid @RequestBody Inscripcion inscripcion) {
        return ResponseEntity.ok(inscripcionServicio.actualizar(id, inscripcion));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        inscripcionServicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}