package Eduperformance.main.repository;

import Eduperformance.main.model.Materia;
import Eduperformance.main.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

// Repositorio de Materia. JpaRepository provee los métodos CRUD básicos (save, findAll, deleteById, etc.)
@Repository
public interface MateriaRepository extends JpaRepository<Materia, Long> {

    // SELECT * FROM materias WHERE profesor_id = ?
    List<Materia> findByProfesor(Usuario profesor);

    // Busca materias en la tabla intermedia "materia_estudiantes" donde aparezca el estudiante
    List<Materia> findByEstudiantesContaining(Usuario estudiante);
}
