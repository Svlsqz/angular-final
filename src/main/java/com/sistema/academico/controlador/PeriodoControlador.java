package com.sistema.academico.controlador;

import com.sistema.academico.modelo.Periodo;
import com.sistema.academico.servicio.PeriodoServicio;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/periodos")
@CrossOrigin(origins = "*")
public class PeriodoControlador {

    @Autowired
    private PeriodoServicio periodoServicio;

    @GetMapping
    public ResponseEntity<List<Periodo>> obtenerTodos() {
        return ResponseEntity.ok(periodoServicio.obtenerTodos());
    }

    @GetMapping("/activos")
    public ResponseEntity<List<Periodo>> obtenerActivos() {
        return ResponseEntity.ok(periodoServicio.obtenerActivos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Periodo> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(periodoServicio.obtenerPorId(id));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Periodo> crear(@Valid @RequestBody Periodo periodo) {
        return ResponseEntity.status(HttpStatus.CREATED).body(periodoServicio.crear(periodo));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Periodo> actualizar(@PathVariable Long id, @Valid @RequestBody Periodo periodo) {
        return ResponseEntity.ok(periodoServicio.actualizar(id, periodo));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        periodoServicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}