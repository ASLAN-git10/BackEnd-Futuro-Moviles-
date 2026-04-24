package Eduperformance.main.controller;

import Eduperformance.main.model.Usuario;
import Eduperformance.main.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

// Controlador REST para usuarios. Ruta base: /api/usuarios
@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    // GET /api/usuarios/estudiantes — Lista usuarios con rol ESTUDIANTE (requiere rol ESTUDIANTE)
    @GetMapping("/estudiantes")
    public ResponseEntity<List<Usuario>> getEstudiantes() {
        return ResponseEntity.ok(usuarioService.obtenerEstudiantes());
    }

    // GET /api/usuarios/docentes — Lista usuarios con rol DOCENTE (requiere rol DOCENTE)
    @GetMapping("/docentes")
    public ResponseEntity<List<Usuario>> getDocentes() {
        return ResponseEntity.ok(usuarioService.obtenerDocentes());
    }

    // POST /api/usuarios/registrar — Crea un nuevo usuario. Endpoint público (sin autenticación).
    // Body: { "nombre": "...", "correo": "...", "contrasena": "...", "rol": "ESTUDIANTE" }
    @PostMapping("/registrar")
    public ResponseEntity<Usuario> registrarUsuario(@RequestBody Usuario usuario) {
        return ResponseEntity.ok(usuarioService.guardarUsuario(usuario));
    }
}
