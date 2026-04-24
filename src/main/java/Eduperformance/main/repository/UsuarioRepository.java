package Eduperformance.main.repository;

import Eduperformance.main.model.Usuario;
import Eduperformance.main.model.Rol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

// Repositorio de Usuario. JpaRepository provee los métodos CRUD básicos (save, findAll, deleteById, etc.)
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // SELECT * FROM usuarios WHERE correo = ? — Usado por CustomUserDetailsService para autenticar
    Optional<Usuario> findByCorreo(String correo);

    // SELECT * FROM usuarios WHERE rol = ? — Filtra por ESTUDIANTE, DOCENTE o ADMINISTRADOR
    List<Usuario> findByRol(Rol rol);
}
