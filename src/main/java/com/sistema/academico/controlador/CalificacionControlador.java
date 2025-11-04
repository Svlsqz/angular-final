package com.sistema.academico.controlador;

import com.sistema.academico.modelo.Calificacion;
import com.sistema.academico.servicio.CalificacionServicio;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/calificaciones")
@CrossOrigin(origins = "*")
public class CalificacionControlador {

    @Autowired
    private CalificacionServicio calificacionServicio;

    @GetMapping
    public ResponseEntity<List<Calificacion>> obtenerTodas() {
        return ResponseEntity.ok(calificacionServicio.obtenerTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Calificacion> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(calificacionServicio.obtenerPorId(id));
    }

    @GetMapping("/inscripcion/{inscripcionId}")
    public ResponseEntity<List<Calificacion>> obtenerPorInscripcion(@PathVariable Long inscripcionId) {
        return ResponseEntity.ok(calificacionServicio.obtenerPorInscripcion(inscripcionId));
    }

    @GetMapping("/estudiante/{estudianteId}")
    public ResponseEntity<List<Calificacion>> obtenerPorEstudiante(@PathVariable Long estudianteId) {
        return ResponseEntity.ok(calificacionServicio.obtenerPorEstudiante(estudianteId));
    }

    @GetMapping("/materia/{materiaId}")
    public ResponseEntity<List<Calificacion>> obtenerPorMateria(@PathVariable Long materiaId) {
        return ResponseEntity.ok(calificacionServicio.obtenerPorMateria(materiaId));
    }

    @GetMapping("/inscripcion/{inscripcionId}/nota-final")
    public ResponseEntity<Map<String, Double>> calcularNotaFinal(@PathVariable Long inscripcionId) {
        Double notaFinal = calificacionServicio.calcularNotaFinal(inscripcionId);
        return ResponseEntity.ok(Map.of("notaFinal", notaFinal));
    }

    @GetMapping("/materia/{materiaId}/estadisticas")
    public ResponseEntity<Map<String, Object>> obtenerEstadisticas(@PathVariable Long materiaId) {
        return ResponseEntity.ok(calificacionServicio.obtenerEstadisticasMateria(materiaId));
    }

    @PostMapping
    public ResponseEntity<Calificacion> crear(@Valid @RequestBody Calificacion calificacion) {
        return ResponseEntity.status(HttpStatus.CREATED).body(calificacionServicio.crear(calificacion));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Calificacion> actualizar(@PathVariable Long id, @Valid @RequestBody Calificacion calificacion) {
        return ResponseEntity.ok(calificacionServicio.actualizar(id, calificacion));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        calificacionServicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}