package Eduperformance.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Punto de entrada de la aplicación Spring Boot.
// @SpringBootApplication activa autoconfiguración, escaneo de componentes y configuración.
@SpringBootApplication
public class MainApplication {

    // Método principal que arranca el servidor embebido (Tomcat) con toda la infraestructura.
    public static void main(String[] args) {
        SpringApplication.run(MainApplication.class, args);
    }
}
