package Eduperformance.main.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

// Configuración central de seguridad: define qué rutas son públicas, cuáles requieren rol,
// el método de autenticación (HTTP Basic) y el cifrado de contraseñas (BCrypt).
@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Se deshabilita CSRF porque la API es stateless
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/usuarios/registrar").permitAll()          // Registro público
                .requestMatchers(
                    "/swagger-ui/**",
                    "/swagger-ui.html",
                    "/v3/api-docs/**",
                    "/v3/api-docs"
                ).permitAll()                                                    // Swagger público
                .requestMatchers("/api/usuarios/estudiantes").hasRole("ESTUDIANTE")
                .requestMatchers("/api/usuarios/docentes").hasRole("DOCENTE")
                .requestMatchers("/api/usuarios/**").hasRole("ADMINISTRADOR")
                .anyRequest().authenticated()                                    // Todo lo demás requiere login
            )
            .httpBasic(basic -> {}); // Autenticación mediante usuario:contraseña en el header

        return http.build();
    }

    // Cifrador de contraseñas con BCrypt. Spring Security lo usa para verificar el login.
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Expone el AuthenticationManager como bean por si se necesita en futuros endpoints de login.
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
