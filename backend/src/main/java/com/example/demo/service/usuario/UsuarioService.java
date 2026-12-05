package com.example.demo.service.usuario;

import com.example.demo.dto.usuario.UsuarioDTO;
import com.example.demo.dto.usuario.UsuarioRequest;
import com.example.demo.entity.usuario.Usuario;
import com.example.demo.exception.common.RecursoNoEncontradoException;
import com.example.demo.mapper.usuario.UsuarioMapper;
import com.example.demo.repository.usuario.UsuarioRepository;
import com.example.demo.validation.UsuarioInput;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validator;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

@Service
@Transactional
public class UsuarioService {

    private final UsuarioRepository repository;
    private final UsuarioMapper mapper;
    private final Validator validator;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    /** Construye el servicio con el acceso a datos, el mapeador y el validador. */
    public UsuarioService(UsuarioRepository repository, UsuarioMapper mapper, Validator validator) {
        this.repository = repository;
        this.mapper = mapper;
        this.validator = validator;
    }

    /** Devuelve todos los usuarios como DTOs. */
    @Transactional(readOnly = true)
    public List<UsuarioDTO> listar() {
        return repository.findAll().stream().map(mapper::toDTO).toList();
    }

    /** Busca un usuario por su identificador y lo convierte a DTO. */
    @Transactional(readOnly = true)
    public UsuarioDTO buscar(Long id) {
        return mapper.toDTO(obtener(id));
    }

    /** Crea, valida y guarda un usuario nuevo con su contraseña cifrada. */
    public UsuarioDTO crear(UsuarioRequest request) {
        Usuario usuario = new Usuario();
        aplicar(usuario, request);
        return mapper.toDTO(repository.save(usuario));
    }

    /** Actualiza los datos de un usuario existente y guarda los cambios. */
    public UsuarioDTO actualizar(Long id, UsuarioRequest request) {
        Usuario usuario = obtener(id);
        aplicar(usuario, request);
        return mapper.toDTO(repository.save(usuario));
    }

    /** Elimina el usuario identificado por el id recibido. */
    public void eliminar(Long id) {
        repository.delete(obtener(id));
    }

    /** Obtiene un usuario o lanza una excepción si no existe. */
    private Usuario obtener(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el usuario con id " + id));
    }

    /** Copia y valida los datos de entrada, cifra la contraseña y la asigna a la entidad. */
    private void aplicar(Usuario usuario, UsuarioRequest request) {
        usuario.setNombre(request.getNombre() == null ? null : request.getNombre().trim());
        usuario.setEmail(request.getEmail() == null ? null : request.getEmail().trim().toLowerCase());
        usuario.setEstado(request.getEstado());
        usuario.setRol(request.getRol() == null ? "USER" : request.getRol().trim().toUpperCase());
        usuario.setPassword(request.getPassword());
        Set<ConstraintViolation<Usuario>> violations = validator.validate(usuario, UsuarioInput.class);
        if (!violations.isEmpty()) {
            throw new ConstraintViolationException(violations);
        }
        usuario.setPasswordHash(passwordEncoder.encode(usuario.getPassword()));
        usuario.setPassword(null);
    }
}
