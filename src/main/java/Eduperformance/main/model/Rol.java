package Eduperformance.main.model;

// Define los roles del sistema. Spring Security los usa con el prefijo "ROLE_" para controlar accesos.
public enum Rol {
    ESTUDIANTE,    // Puede consultar sus propias notas
    DOCENTE,       // Puede registrar y gestionar notas
    ADMINISTRADOR  // Acceso completo al sistema
}