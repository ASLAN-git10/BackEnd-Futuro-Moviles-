package Eduperformance.main.model;

import jakarta.persistence.*;
import lombok.Data;

// Entidad mapeada a la tabla "usuarios". Representa a cualquier usuario del sistema.
@Data
@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // ID autoincremental
    private long id;

    private String nombre;

    @Column(unique = true, nullable = false) // El correo es único y obligatorio; se usa para el login
    private String correo;

    @Column(nullable = false) // Se almacena cifrada con BCrypt, nunca en texto plano
    private String contrasena;

    @Enumerated(EnumType.STRING) // Guarda el rol como texto ("ESTUDIANTE", "DOCENTE", "ADMINISTRADOR")
    private Rol rol;
}