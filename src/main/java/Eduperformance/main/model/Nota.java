package Eduperformance.main.model;

import jakarta.persistence.*;
import lombok.Data;

// Entidad mapeada a la tabla "notas". Representa la calificación de un estudiante en una materia.
@Data
@Entity
@Table(name = "notas")
public class Nota {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // ID autoincremental
    private Long id;

    @Column(nullable = false) // La nota es obligatoria (ej: 4.5)
    private Double valor;

    private String descripcion; // Opcional (ej: "Parcial 1")

    @ManyToOne
    @JoinColumn(name = "estudiante_id", nullable = false) // Llave foránea obligatoria al estudiante
    private Usuario estudiante;

    @ManyToOne
    @JoinColumn(name = "materia_id", nullable = false) // Llave foránea obligatoria a la materia
    private Materia materia;
}
