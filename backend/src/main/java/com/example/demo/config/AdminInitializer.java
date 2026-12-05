package com.example.demo.config;

import com.example.demo.entity.usuario.Usuario;
import com.example.demo.repository.usuario.UsuarioRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminInitializer {

    @Bean
    public CommandLineRunner createInitialAdmin(
            UsuarioRepository repository,
            PasswordEncoder passwordEncoder,
            @Value("${app.admin.email:}") String email,
            @Value("${app.admin.password:}") String password,
            @Value("${app.admin.name:Administrador}") String name) {
        return args -> {
            if (email.isBlank() || password.isBlank()) {
                return;
            }
            if (repository.findByEmailIgnoreCase(email).isPresent()) {
                return;
            }
            if (password.length() < 12) {
                throw new IllegalStateException("ADMIN_PASSWORD debe tener al menos 12 caracteres");
            }

            Usuario admin = new Usuario();
            admin.setNombre(name);
            admin.setEmail(email.trim().toLowerCase());
            admin.setEstado(true);
            admin.setRol("ADMIN");
            admin.setPasswordHash(passwordEncoder.encode(password));
            repository.save(admin);
        };
    }
}
