package com.example.demo.controller.usuario;

import com.example.demo.dto.common.ResponseApi;
import com.example.demo.dto.usuario.UsuarioDTO;
import com.example.demo.dto.usuario.UsuarioRequest;
import com.example.demo.service.usuario.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UsuarioControllerImpl implements UsuarioApi {

    private final UsuarioService service;

    /** Recibe el servicio que ejecuta las operaciones de usuarios. */
    public UsuarioControllerImpl(UsuarioService service) {
        this.service = service;
    }

    /** Lista usuarios y devuelve el resultado con HTTP 200. */
    @Override
    public ResponseEntity<ResponseApi<List<UsuarioDTO>>> listar() {
        return ResponseEntity.ok(ResponseApi.success(service.listar(), "Usuarios listados correctamente"));
    }

    /** Busca un usuario por id y devuelve su representación. */
    @Override
    public ResponseEntity<ResponseApi<UsuarioDTO>> buscar(Long id) {
        return ResponseEntity.ok(ResponseApi.success(service.buscar(id), "Usuario encontrado"));
    }

    /** Crea un usuario y responde con HTTP 201. */
    @Override
    public ResponseEntity<ResponseApi<UsuarioDTO>> crear(UsuarioRequest request) {
        return ResponseEntity.status(201)
                .body(ResponseApi.success(service.crear(request), "Usuario creado correctamente"));
    }

    /** Actualiza un usuario existente y responde con HTTP 200. */
    @Override
    public ResponseEntity<ResponseApi<UsuarioDTO>> actualizar(Long id, UsuarioRequest request) {
        return ResponseEntity.ok(ResponseApi.success(service.actualizar(id, request), "Usuario actualizado correctamente"));
    }

    /** Elimina un usuario y responde con un mensaje de confirmación. */
    @Override
    public ResponseEntity<ResponseApi<Void>> eliminar(Long id) {
        service.eliminar(id);
        return ResponseEntity.ok(ResponseApi.success(null, "Usuario eliminado correctamente"));
    }
}
