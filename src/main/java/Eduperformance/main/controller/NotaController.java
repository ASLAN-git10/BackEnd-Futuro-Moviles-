package Eduperformance.main.controller;

import Eduperformance.main.model.Nota;
import Eduperformance.main.service.NotaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// Controlador REST para notas académicas. Ruta base: /api/notas
@RestController
@RequestMapping("/api/notas")
@RequiredArgsConstructor
public class NotaController {

    private final NotaService notaService;

    // POST /api/notas — Registra una nota para un estudiante en una materia
    // Body: { "valor": 4.5, "descripcion": "Parcial 1", "estudiante": {"id": 2}, "materia": {"id": 1} }
    @PostMapping
    public ResponseEntity<Nota> crearNota(@RequestBody Nota nota) {
        return ResponseEntity.ok(notaService.guardarNota(nota));
    }

    // DELETE /api/notas/{id} — Elimina una nota por su ID. Retorna 204 No Content.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarNota(@PathVariable Long id) {
        notaService.eliminarNota(id);
        return ResponseEntity.noContent().build();
    }
}
