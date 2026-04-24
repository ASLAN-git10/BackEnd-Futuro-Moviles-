package Eduperformance.main.controller;

import Eduperformance.main.model.Materia;
import Eduperformance.main.service.MateriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

// Controlador REST para materias. Ruta base: /api/materias
@RestController
@RequestMapping("/api/materias")
@RequiredArgsConstructor
public class MateriaController {

    private final MateriaService materiaService;

    // GET /api/materias — Retorna todas las materias
    @GetMapping
    public ResponseEntity<List<Materia>> obtenerTodas() {
        return ResponseEntity.ok(materiaService.obtenerTodas());
    }

    // POST /api/materias — Crea una nueva materia con los datos del body JSON
    @PostMapping
    public ResponseEntity<Materia> crearMateria(@RequestBody Materia materia) {
        return ResponseEntity.ok(materiaService.guardarMateria(materia));
    }

    // DELETE /api/materias/{id} — Elimina una materia por su ID. Retorna 204 No Content.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarMateria(@PathVariable Long id) {
        materiaService.eliminarMateria(id);
        return ResponseEntity.noContent().build();
    }
}
