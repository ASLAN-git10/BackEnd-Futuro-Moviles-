package Eduperformance.main.service;

import Eduperformance.main.model.Materia;
import Eduperformance.main.model.Usuario;
import Eduperformance.main.repository.MateriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

// Capa de lógica de negocio para materias. Intermedia entre el Controller y el Repository.
@Service
@RequiredArgsConstructor
public class MateriaService {

    private final MateriaRepository materiaRepository;

    // Retorna todas las materias registradas
    public List<Materia> obtenerTodas() {
        return materiaRepository.findAll();
    }

    // Retorna las materias asignadas a un docente específico
    public List<Materia> obtenerPorProfesor(Usuario profesor) {
        return materiaRepository.findByProfesor(profesor);
    }

    // Retorna las materias en las que está inscrito un estudiante
    public List<Materia> obtenerPorEstudiante(Usuario estudiante) {
        return materiaRepository.findByEstudiantesContaining(estudiante);
    }

    // Crea o actualiza una materia (INSERT si no tiene ID, UPDATE si ya lo tiene)
    public Materia guardarMateria(Materia materia) {
        return materiaRepository.save(materia);
    }

    // Elimina una materia por su ID
    public void eliminarMateria(Long id) {
        materiaRepository.deleteById(id);
    }
}
