package Eduperformance.main.service;

import Eduperformance.main.model.Materia;
import Eduperformance.main.model.Nota;
import Eduperformance.main.model.Usuario;
import Eduperformance.main.repository.NotaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

// Capa de lógica de negocio para notas. Intermedia entre el Controller y el Repository.
@Service
@RequiredArgsConstructor
public class NotaService {

    private final NotaRepository notaRepository;

    // Retorna todas las notas de un estudiante en todas sus materias
    public List<Nota> obtenerPorEstudiante(Usuario estudiante) {
        return notaRepository.findByEstudiante(estudiante);
    }

    // Retorna todas las notas registradas en una materia
    public List<Nota> obtenerPorMateria(Materia materia) {
        return notaRepository.findByMateria(materia);
    }

    // Retorna las notas de un estudiante en una materia específica
    public List<Nota> obtenerPorEstudianteYMateria(Usuario estudiante, Materia materia) {
        return notaRepository.findByEstudianteAndMateria(estudiante, materia);
    }

    // Crea o actualiza una nota (INSERT si no tiene ID, UPDATE si ya lo tiene)
    public Nota guardarNota(Nota nota) {
        return notaRepository.save(nota);
    }

    // Elimina una nota por su ID
    public void eliminarNota(Long id) {
        notaRepository.deleteById(id);
    }
}
