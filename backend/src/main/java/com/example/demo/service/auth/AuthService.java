package com.example.demo.service.auth;

import com.example.demo.dto.auth.LoginRequest;
import com.example.demo.dto.auth.LoginResponse;
import com.example.demo.entity.usuario.Usuario;
import com.example.demo.exception.auth.CredencialesInvalidasException;
import com.example.demo.repository.usuario.UsuarioRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class AuthService {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtEncoder jwtEncoder;
    private final long expirationSeconds;

    public AuthService(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder,
            JwtEncoder jwtEncoder,
            @Value("${app.jwt.expiration-seconds:3600}") long expirationSeconds) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtEncoder = jwtEncoder;
        this.expirationSeconds = expirationSeconds;
    }

    /** Valida las credenciales y genera un JWT firmado con el rol del usuario. */
    public LoginResponse login(LoginRequest request) {
        if (request == null || request.getEmail() == null || request.getPassword() == null) {
            throw new IllegalArgumentException("Debes proporcionar correo y contraseña");
        }

        Usuario usuario = usuarioRepository.findByEmailIgnoreCase(request.getEmail().trim())
                .filter(candidato -> Boolean.TRUE.equals(candidato.getEstado()))
                .filter(candidato -> passwordEncoder.matches(request.getPassword(), candidato.getPasswordHash()))
                .orElseThrow(CredencialesInvalidasException::new);

        Instant issuedAt = Instant.now();
        Instant expiresAt = issuedAt.plusSeconds(expirationSeconds);
        String authority = "ROLE_" + usuario.getRol().toUpperCase();
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("usuarios-api")
                .issuedAt(issuedAt)
                .expiresAt(expiresAt)
                .subject(usuario.getEmail())
                .claim("roles", List.of(authority))
                .build();

        String token = jwtEncoder.encode(JwtEncoderParameters.from(
                JwsHeader.with(MacAlgorithm.HS256).build(), claims)).getTokenValue();
        return new LoginResponse(token, "Bearer", expirationSeconds, usuario.getRol(), usuario.getEmail());
    }
}
