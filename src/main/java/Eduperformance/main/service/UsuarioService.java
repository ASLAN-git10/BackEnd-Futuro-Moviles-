package Eduperformance.main.service;

import Eduperformance.main.model.Rol;
import Eduperformance.main.model.Usuario;
import Eduperformance.main.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

// Capa de lógica de negocio para usuarios. Intermedia entre el Controller y el Repository.
@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder; // Inyectado desde SecurityConfig (BCrypt)

    // Retorna todos los usuarios con rol ESTUDIANTE
    public List<Usuario> obtenerEstudiantes() {
        return usuarioRepository.findByRol(Rol.ESTUDIANTE);
    }

    // Retorna todos los usuarios con rol DOCENTE
    public List<Usuario> obtenerDocentes() {
        return usuarioRepository.findByRol(Rol.DOCENTE);
    }

    // Busca un usuario por correo — retorna Optional para evitar NullPointerException
    public Optional<Usuario> buscarPorCorreo(String correo) {
        return usuarioRepository.findByCorreo(correo);
    }

    // Crea o actualiza un usuario. Cifra la contraseña con BCrypt antes de guardar.
    public Usuario guardarUsuario(Usuario usuario) {
        usuario.setContrasena(passwordEncoder.encode(usuario.getContrasena()));
        return usuarioRepository.save(usuario);
    }
}
