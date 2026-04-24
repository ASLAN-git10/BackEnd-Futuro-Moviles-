package Eduperformance.main.repository;

import Eduperformance.main.model.Materia;
import Eduperformance.main.model.Usuario;
import Eduperformance.main.model.Nota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

// Repositorio de Nota. JpaRepository provee los métodos CRUD básicos (save, findAll, deleteById, etc.)
@Repository
public interface NotaRepository extends JpaRepository<Nota, Long> {

    // SELECT * FROM notas WHERE estudiante_id = ?
    List<Nota> findByEstudiante(Usuario estudiante);

    // SELECT * FROM notas WHERE materia_id = ?
    List<Nota> findByMateria(Materia materia);

    // SELECT * FROM notas WHERE estudiante_id = ? AND materia_id = ?
    List<Nota> findByEstudianteAndMateria(Usuario estudiante, Materia materia);
}