package Eduperformance.main.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

// Entidad mapeada a la tabla "materias". Tiene un docente responsable y varios estudiantes inscritos.
@Data
@Entity
@Table(name = "materias")
public class Materia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // ID autoincremental
    private Long id;

    @Column(nullable = false) // Nombre obligatorio
    private String nombre;

    private String descripcion; // Opcional

    @ManyToOne
    @JoinColumn(name = "profesor_id") // Llave foránea hacia la tabla "usuarios"
    private Usuario profesor; // Un docente puede tener muchas materias

    @ManyToMany
    @JoinTable(
        name = "materia_estudiantes",              // Tabla intermedia para la relación N:M
        joinColumns = @JoinColumn(name = "materia_id"),
        inverseJoinColumns = @JoinColumn(name = "estudiante_id")
    )
    private List<Usuario> estudiantes; // Estudiantes inscritos en esta materia
}
